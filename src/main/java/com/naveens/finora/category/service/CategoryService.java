package com.naveens.finora.category.service;

import com.naveens.finora.auth.service.CurrentUserService;
import com.naveens.finora.budget.repository.BudgetRepository;
import com.naveens.finora.category.dto.request.CreateCategoryRequestDto;
import com.naveens.finora.category.dto.response.CategoryResponseDto;
import com.naveens.finora.category.entity.Category;
import com.naveens.finora.category.mapper.CategoryMapper;
import com.naveens.finora.category.repository.CategoryRepository;
import com.naveens.finora.exception.CategoryAlreadyExistsException;
import com.naveens.finora.exception.CategoryInUseException;
import com.naveens.finora.exception.CategoryNotFoundException;
import com.naveens.finora.expense.repository.ExpenseRepository;
import com.naveens.finora.user.entity.User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CategoryService {
    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;
    private final CurrentUserService currentUserService;
    private final ExpenseRepository expenseRepository;
    private final BudgetRepository budgetRepository;

    public CategoryService(CategoryRepository categoryRepository, CategoryMapper categoryMapper, CurrentUserService currentUserService, ExpenseRepository expenseRepository, BudgetRepository budgetRepository){
        this.categoryRepository = categoryRepository;
        this.categoryMapper = categoryMapper;
        this.currentUserService = currentUserService;
        this.budgetRepository = budgetRepository;
        this.expenseRepository = expenseRepository;

    }

    private User getCurrentUser(){
        return currentUserService.getCurrentUser();
    }

    @Transactional
    public CategoryResponseDto create(CreateCategoryRequestDto request){
        User user = getCurrentUser();

        if(categoryRepository.existsByUserIdAndName(user.getId(), request.getName())){
            throw new CategoryAlreadyExistsException("Category already exists.");
        }
        Category category = categoryMapper.toEntity(request);
        category.setUser(user);

        Category savedCategory = categoryRepository.save(category);
        return categoryMapper.toResponse(savedCategory);
    }

    @Transactional(readOnly = true)
    public List<CategoryResponseDto> getAllCategories(){
        User user = getCurrentUser();

        List<Category> categories = categoryRepository.findByUserIdOrderByNameAsc(user.getId());

        return categories.stream()
                .map(categoryMapper::toResponse)
                .toList();

    }
@Transactional(readOnly = true)
    public CategoryResponseDto getCategoryById(Long id){

        User user = getCurrentUser();

        Category category = categoryRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(()-> new CategoryNotFoundException("Category not found."));
        return categoryMapper.toResponse(category);
    }
    @Transactional
    public CategoryResponseDto updateCategory(Long id, CreateCategoryRequestDto request){
        User user = getCurrentUser();

        Category category = categoryRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new CategoryNotFoundException("Category not found."));

        if(categoryRepository.existsByUserIdAndNameAndIdNot(user.getId(), request.getName(), id)){
            throw new CategoryAlreadyExistsException("Category already exists.");
        }
        category.setName(request.getName());
        category.setDescription(request.getDescription());

        Category updatedCategory = categoryRepository.save(category);

        return categoryMapper.toResponse(updatedCategory);
    }

    @Transactional
    public void deleteCategory(Long id){

        User user = getCurrentUser();

        Category category = categoryRepository.findByIdAndUserId(id, user.getId())
                        .orElseThrow(()-> new CategoryNotFoundException("Category not found."));

        boolean hasExpenses = expenseRepository.existsByCategoryId(id);
        boolean hasBudgets = budgetRepository.existsByCategoryId(id);

        if(hasExpenses || hasBudgets){
            throw new CategoryInUseException("Category cannot be deleted because it is used by expenses or budgets");
        }
        categoryRepository.delete(category);
    }
}
