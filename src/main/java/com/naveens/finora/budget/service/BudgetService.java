package com.naveens.finora.budget.service;


import com.naveens.finora.auth.service.CurrentUserService;
import com.naveens.finora.budget.dto.request.CreateBudgetRequestDto;
import com.naveens.finora.budget.dto.response.BudgetResponseDto;
import com.naveens.finora.budget.entity.Budget;
import com.naveens.finora.budget.mapper.BudgetMapper;
import com.naveens.finora.budget.repository.BudgetRepository;
import com.naveens.finora.category.entity.Category;
import com.naveens.finora.category.repository.CategoryRepository;
import com.naveens.finora.exception.BudgetAlreadyExistsException;
import com.naveens.finora.exception.BudgetNotFoundException;
import com.naveens.finora.exception.CategoryNotFoundException;
import com.naveens.finora.exception.InvalidBudgetFilterException;
import com.naveens.finora.user.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class BudgetService {

    private final BudgetMapper budgetMapper;
    private final BudgetRepository budgetRepository;
    private final CategoryRepository categoryRepository;
    private final CurrentUserService currentUserService;

    private User getCurrentUser(){
        return currentUserService.getCurrentUser();
    }

    @Transactional
    public BudgetResponseDto createBudget(CreateBudgetRequestDto request){
        User user = getCurrentUser();

        Category category = categoryRepository.findByIdAndUserId(request.getCategoryId(),user.getId())
                .orElseThrow(()-> new CategoryNotFoundException("Category Not found."));

        boolean exists = budgetRepository.existsByUserIdAndCategoryIdAndMonthAndYear(user.getId(), request.getCategoryId(), request.getMonth(), request.getYear());

        if(exists){
            throw new BudgetAlreadyExistsException("Budget already exists for this category and month.");
        }

        Budget budget = budgetMapper.toEntity(request);
        budget.setCategory(category);
        budget.setUser(user);

        Budget savedBudget = budgetRepository.save(budget);

        return budgetMapper.toResponse(savedBudget);
    }

    @Transactional(readOnly = true)
    public Page<BudgetResponseDto> getAllBudgets(
            Integer year,
            Integer month,
            Long categoryId,
            Pageable pageable){
        if(year != null && year < 2000){
            throw new InvalidBudgetFilterException(
                    "Year must be 2000 or later."
            );
        }

        if(month != null && (month < 1 || month > 12)){
            throw new InvalidBudgetFilterException(
                    "Month must be between 1 to 12."
            );
        }

        User user = getCurrentUser();

        return budgetRepository.findFilterBudgets(user.getId(), year, month, categoryId,pageable).map(budgetMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public BudgetResponseDto getBudgetById(Long id){
        User user = getCurrentUser();

        Budget budget = budgetRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(()-> new BudgetNotFoundException("budget Not found."));

        return budgetMapper.toResponse(budget);
    }

    @Transactional
    public BudgetResponseDto updateBudgetById(Long id, CreateBudgetRequestDto request){
        User user = getCurrentUser();

        Budget budget = budgetRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(()-> new BudgetNotFoundException("Budget not found."));

        Category category = categoryRepository.findByIdAndUserId(request.getCategoryId(), user.getId())
                .orElseThrow(()-> new CategoryNotFoundException("Category not found."));

        boolean exists = budgetRepository.existsByUserIdAndCategoryIdAndMonthAndYearAndIdNot(user.getId(), request.getCategoryId(), request.getMonth(), request.getYear(), id);

        if(exists){
            throw new BudgetAlreadyExistsException("Budget already exists for this category and month.");
        }

        budget.setAmount(request.getAmount());
        budget.setYear(request.getYear());
        budget.setMonth(request.getMonth());
        budget.setCategory(category);

        Budget updatedbudget = budgetRepository.save(budget);

        return budgetMapper.toResponse(updatedbudget);
    }

    @Transactional
    public void deleteBudgetById(Long id){
        User user = getCurrentUser();

        Budget budget = budgetRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(()-> new BudgetNotFoundException("Budget not found."));

        budgetRepository.delete(budget);
    }
}
