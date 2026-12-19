package com.naveens.finora.income.service;


import com.naveens.finora.auth.service.CurrentUserService;
import com.naveens.finora.exception.IncomeNotFoundException;
import com.naveens.finora.exception.IncomeSourceNotFoundException;
import com.naveens.finora.exception.InvalidDateRangeException;
import com.naveens.finora.income.dto.request.CreateIncomeRequestDto;
import com.naveens.finora.income.dto.response.IncomeResponseDto;
import com.naveens.finora.income.entity.Income;
import com.naveens.finora.income.mapper.IncomeMapper;
import com.naveens.finora.income.repository.IncomeRepository;
import com.naveens.finora.incomeSource.entity.IncomeSource;
import com.naveens.finora.incomeSource.repository.IncomeSourceRepository;
import com.naveens.finora.user.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
public class IncomeService {
    private final IncomeRepository incomeRepository;
    private final IncomeMapper incomeMapper;
    private final IncomeSourceRepository incomeSourceRepository;
    private final CurrentUserService currentUserService;
    public IncomeService(IncomeSourceRepository incomeSourceRepository, IncomeRepository incomeRepository, IncomeMapper incomeMapper, CurrentUserService currentUserService){
        this.incomeMapper = incomeMapper;
        this.incomeRepository = incomeRepository;
        this.incomeSourceRepository = incomeSourceRepository;
        this.currentUserService = currentUserService;
    }

    private User getCurrentUser(){
        return currentUserService.getCurrentUser();
    }

    @Transactional
    public IncomeResponseDto create(CreateIncomeRequestDto request){

        User user = getCurrentUser();

        IncomeSource incomeSource = incomeSourceRepository.findByIdAndUserId(request.getIncomeSourceId(), user.getId())
                .orElseThrow(()-> new IncomeSourceNotFoundException("Income source not found"));

        Income income = incomeMapper.toEntity(request);

        income.setUser(user);
        income.setIncomeSource(incomeSource);

        Income savedIncome = incomeRepository.save(income);

        return incomeMapper.toResponse(savedIncome);
    }

    @Transactional(readOnly = true)
    public Page<IncomeResponseDto> getAllIncomes(
            LocalDate startDate,
            LocalDate endDate,
            Long incomeSourceId,
            Pageable pageable){

            if(startDate != null && endDate != null && startDate.isAfter(endDate)){
                throw new InvalidDateRangeException("Start date cannot be after end date.");
            }

        Long userId = getCurrentUser().getId();

        return incomeRepository.findFilteredIncomes(userId, startDate,endDate, incomeSourceId,pageable).map(incomeMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public IncomeResponseDto getById(Long id){
        User user = getCurrentUser();

        Income income = incomeRepository
                .findByIdAndUserId(id, user.getId())
                .orElseThrow(()-> new IncomeNotFoundException("Income not found."));

        return incomeMapper.toResponse(income);
    }

    @Transactional
    public IncomeResponseDto updateIncome(Long id, CreateIncomeRequestDto request){
        User user = getCurrentUser();

        Income income = incomeRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(()-> new IncomeNotFoundException("Income not found."));

        IncomeSource incomeSource = incomeSourceRepository.findByIdAndUserId(request.getIncomeSourceId(), user.getId())
                .orElseThrow(()-> new IncomeSourceNotFoundException("Income source not found."));

        income.setIncomeSource(incomeSource);
        income.setAmount(request.getAmount());
        income.setReceivedDate(request.getReceivedDate());
        income.setDescription(request.getDescription());

        Income updatedIncome = incomeRepository.save(income);

        return incomeMapper.toResponse(updatedIncome);
    }

    @Transactional
public void deleteIncome(Long id){
        User user = getCurrentUser();

        Income income = incomeRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(()-> new IncomeNotFoundException("Income Not found."));



        incomeRepository.delete(income);

}

}
