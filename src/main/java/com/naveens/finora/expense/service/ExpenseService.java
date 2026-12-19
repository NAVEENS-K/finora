package com.naveens.finora.expense.service;


import com.naveens.finora.auth.service.CurrentUserService;
import com.naveens.finora.category.entity.Category;
import com.naveens.finora.category.repository.CategoryRepository;
import com.naveens.finora.exception.CategoryNotFoundException;
import com.naveens.finora.exception.ExpenseNotFoundException;
import com.naveens.finora.exception.InvalidDateRangeException;
import com.naveens.finora.expense.dto.request.CreateExpenseRequestDto;
import com.naveens.finora.expense.dto.response.ExpenseResponseDto;
import com.naveens.finora.expense.entity.Expense;
import com.naveens.finora.expense.mapper.ExpenseMapper;
import com.naveens.finora.expense.repository.ExpenseRepository;
import com.naveens.finora.user.entity.User;
import lombok.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class ExpenseService {
    private final ExpenseRepository expenseRepository;
    private final ExpenseMapper expenseMapper;
    private final CategoryRepository categoryRepository;
    private final CurrentUserService currentUserService;

    private User getCurrentUser(){
        return currentUserService.getCurrentUser();
    }

    @Transactional
    private Category resolveCategory(User user, Long categoryId){
        if(categoryId!=null){
            return categoryRepository.findByIdAndUserId(categoryId, user.getId())
                    .orElseThrow(()-> new CategoryNotFoundException("Category not found."));
        }
        return categoryRepository.findByUserIdAndName(user.getId(), "Uncategorized")
                .orElseGet(()-> {
                    Category category = new Category();
                    category.setName("Uncategorized");
                    category.setUser(user);

                    return categoryRepository.save(category);
                });
    }

    @Transactional
    public ExpenseResponseDto createExpense(CreateExpenseRequestDto request){
        User user = getCurrentUser();

        Category category = resolveCategory(user, request.getCategoryId());

        Expense expense = expenseMapper.toEntity(request);

        expense.setUser(user);
        expense.setCategory(category);

        Expense savedExpense = expenseRepository.save(expense);

        return expenseMapper.toResponse(savedExpense);
    }


    @Transactional( readOnly = true)
    public Page<ExpenseResponseDto> getAllExpenses(
            LocalDate startDate,
            LocalDate endDate,
            Long categoryId,
            Pageable pageable
    ){

        if(startDate != null && endDate != null && startDate.isAfter(endDate)){
            throw new InvalidDateRangeException("Start data cannot be after end date.");
        }
        Long userId = currentUserService.getCurrentUser().getId();

        Page<Expense> expenses = expenseRepository.findFilteredExpenses(
                userId,
                startDate,
                endDate,
                categoryId,
                pageable
        );

        return expenses.map(expenseMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public ExpenseResponseDto getExpenseById(Long id){
        User user = getCurrentUser();

        Expense expense = expenseRepository
                .findByIdAndUserId(id, user.getId())
                .orElseThrow(()-> new ExpenseNotFoundException("Expense Not found."));

        return expenseMapper.toResponse(expense);
    }

    @Transactional
    public ExpenseResponseDto updateExpense(Long id, CreateExpenseRequestDto request){
        User user = getCurrentUser();

        Expense expense = expenseRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(()-> new ExpenseNotFoundException("Expense not found."));
        Category category = resolveCategory(user, request.getCategoryId());

        expense.setExpenseDate(request.getExpenseDate());
        expense.setAmount(request.getAmount());
        expense.setDescription(request.getDescription());
        expense.setCategory(category);

        Expense updatedExpense = expenseRepository.save(expense);

        return expenseMapper.toResponse(updatedExpense);
    }

    @Transactional
    public void deleteExpense(Long id){
        User user = getCurrentUser();

        Expense expense = expenseRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(()-> new ExpenseNotFoundException("Expense not found."));

        expenseRepository.delete(expense);
    }
}
