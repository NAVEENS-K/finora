package com.naveens.finora.expense.repository;

import com.naveens.finora.expense.entity.Expense;
import jakarta.persistence.criteria.CriteriaBuilder;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    @Query("""
            SELECT COALESCE(SUM(e.amount), 0)
            FROM Expense e
            WHERE e.user.id = :userId
            AND e.expenseDate >= :startDate
            AND e.expenseDate <= :endDate
            """)
    BigDecimal getTotalExpense(
            @Param("userId") Long userId,
            @Param("startDate")LocalDate startDate,
            @Param("endDate") LocalDate endDate
            );

    @Query("""
            SELECT e.category.id, e.category.name, COALESCE(SUM(e.amount), 0)
            FROM Expense e
            WHERE e.user.id = :userId
            AND e.expenseDate >= :startDate
            AND e.expenseDate <= :endDate
            GROUP BY e.category.id, e.category.name
            """)
    List<Object[]> getCategoryExpenseSummary(
            @Param("userId") Long userId,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate
    );

    Page<Expense> findByUserId(Long userId ,Pageable pageable);

    Optional<Expense> findByIdAndUserId(Long id, Long userId);

    boolean existsByCategoryId(Long categoryId);

    @Query("""
            SELECT e FROM Expense e
            WHERE e.user.id = :userId
            AND (:startDate IS NULL OR e.expenseDate >= :startDate)
            AND (:endDate IS NULL OR e.expenseDate <= :endDate)
            AND (:categoryId IS NULL OR e.category.id = :categoryId)
            """)
    Page<Expense> findFilteredExpenses(
            @Param("userId") Long userId,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate,
            @Param("categoryId") Long categoryId,
            Pageable pageable
    );
    @Query("""
            SELECT COALESCE(SUM(e.amount), 0)
            FROM Expense e 
            WHERE e.user.id = :userId
            AND e.expenseDate BETWEEN :startDate AND :endDate
            AND EXISTS (
                SELECT b.id
                FROM Budget b
                WHERE b.user.id = :userId
                AND b.category.id = e.category.id
                AND b.month = :month
                AND b.year = :year
            )
            """)
BigDecimal getTotalBudgetedExpense(
            @Param("userId") Long userId,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate,
            @Param("month") Integer month,
            @Param("year") Integer year
            );
}
