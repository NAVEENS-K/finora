package com.naveens.finora.dashboard.service;

import com.naveens.finora.auth.service.CurrentUserService;
import com.naveens.finora.budget.entity.Budget;
import com.naveens.finora.budget.repository.BudgetRepository;
import com.naveens.finora.dashboard.dto.CategoryExpenseResponseDto;
import com.naveens.finora.dashboard.dto.DashboardResponseDto;
import com.naveens.finora.expense.repository.ExpenseRepository;
import com.naveens.finora.income.repository.IncomeRepository;
import com.naveens.finora.user.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class DashboardService {

    private final IncomeRepository incomeRepository;
    private final BudgetRepository budgetRepository;
    private final ExpenseRepository expenseRepository;
    private final CurrentUserService currentUserService;

    private User getCurrentUser(){
        return currentUserService.getCurrentUser();
    }

    private List<CategoryExpenseResponseDto> getCategoryExpenseSummary(
            User user,
            LocalDate startDate,
            LocalDate endDate,
            Integer month,
            Integer year
    ){
       List<Budget> budgets =
               budgetRepository.findAllByUserIdAndMonthAndYear(user.getId(), month, year);
       List<Object[]> expenseResults =
               expenseRepository.getCategoryExpenseSummary(
                       user.getId(), startDate, endDate
               );

       Map<Long, Object[]> expenseMap = expenseResults.stream()
               .collect(Collectors.toMap(
                       result -> (Long) result[0],
                       result-> result
               ));

       return budgets.stream()
               .map(budget -> {
                   Long categoryId = budget.getCategory().getId();
                   String categoryName = budget.getCategory().getName();

                   Object[] expense = expenseMap.get(categoryId);

                   BigDecimal totalSpent = expense != null ? (BigDecimal) expense[2]: BigDecimal.ZERO;

                   BigDecimal budgetAmount = budget.getAmount();

                   BigDecimal remainingAmount = budgetAmount.subtract(totalSpent);

                   BigDecimal budgetUsagePercentage = budgetAmount.compareTo(BigDecimal.ZERO)>0
                           ? totalSpent.divide(budgetAmount, 4, RoundingMode.HALF_UP).multiply(BigDecimal.valueOf(100)) : BigDecimal.ZERO;

                   return CategoryExpenseResponseDto.builder()
                           .categoryId(categoryId)
                           .CategoryName(categoryName)
                           .totalSpent(totalSpent)
                           .budgetAmount(budgetAmount)
                           .remainingAmount(remainingAmount)
                           .budgetUsagePercentage(budgetUsagePercentage)
                           .build();
               }).toList();
    }

    @Transactional(readOnly = true)
    public DashboardResponseDto getDashboard(Integer month, Integer year){
        User user = getCurrentUser();

        LocalDate startDate = LocalDate.of(year, month, 1);
        LocalDate endDate = startDate.withDayOfMonth(startDate.lengthOfMonth());

        BigDecimal totalIncome =
                incomeRepository.getTotalIncome(user.getId(), startDate, endDate);

        BigDecimal totalExpense =
                expenseRepository.getTotalExpense(user.getId(), startDate, endDate);

        BigDecimal savings =
                totalIncome.subtract(totalExpense);

        BigDecimal savingsRate = BigDecimal.ZERO;

        if(totalIncome.compareTo(BigDecimal.ZERO) > 0){
            savingsRate = savings.divide(totalIncome, 4, RoundingMode.HALF_UP)
                    .multiply(BigDecimal.valueOf(100));
        }

        BigDecimal totalBudget = budgetRepository.getTotalBudget(user.getId(), month, year);

        BigDecimal totalBudgetSpent = null;
        BigDecimal remainingBudget = null;

        if(totalBudget.compareTo(BigDecimal.ZERO)> 0){
            totalBudgetSpent = expenseRepository.getTotalBudgetedExpense(user.getId(), startDate, endDate, month, year);
            remainingBudget = totalBudget.subtract(totalBudgetSpent);
        }else{
            totalBudget = null;
        }


        List<CategoryExpenseResponseDto> categoryExpenses = getCategoryExpenseSummary(user, startDate, endDate, month, year);

        return DashboardResponseDto.builder()
                .month(month)
                .year(year)
                .totalIncome(totalIncome)
                .totalExpense(totalExpense)
                .savings(savings)
                .savingsRate(savingsRate)
                .totalBudget(totalBudget)
                .totalBudgetSpent(totalBudgetSpent)
                .remainingBudget(remainingBudget)
                .categoryExpenses(categoryExpenses)
                .build();
    }
}
