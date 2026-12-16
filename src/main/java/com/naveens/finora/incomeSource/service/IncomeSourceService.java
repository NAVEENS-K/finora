package com.naveens.finora.incomeSource.service;

import com.naveens.finora.auth.service.CurrentUserService;
import com.naveens.finora.exception.IncomeSourceAlreadyExistsException;
import com.naveens.finora.exception.IncomeSourceInUseException;
import com.naveens.finora.exception.IncomeSourceNotFoundException;
import com.naveens.finora.income.repository.IncomeRepository;
import com.naveens.finora.incomeSource.dto.request.CreateIncomeSourceRequestDto;
import com.naveens.finora.incomeSource.dto.response.IncomeSourceResponseDto;
import com.naveens.finora.incomeSource.entity.IncomeSource;
import com.naveens.finora.incomeSource.mapper.IncomeSourceMapper;
import com.naveens.finora.incomeSource.repository.IncomeSourceRepository;
import com.naveens.finora.user.entity.User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class IncomeSourceService {
    private final IncomeSourceRepository incomeSourceRepository;
    private final IncomeSourceMapper incomeSourceMapper;
    private final CurrentUserService currentUserService;
    private final IncomeRepository incomeRepository;

    public IncomeSourceService(IncomeSourceRepository incomeSourceRepository, IncomeSourceMapper incomeSourceMapper, CurrentUserService currentUserService, IncomeRepository incomeRepository){

        this.incomeSourceRepository = incomeSourceRepository;
        this.incomeSourceMapper = incomeSourceMapper;
        this.currentUserService = currentUserService;
        this.incomeRepository = incomeRepository;
    }

    private User getCurrentUser(){
        return currentUserService.getCurrentUser();
    }

    @Transactional
    public IncomeSourceResponseDto create(CreateIncomeSourceRequestDto request){
        User user = getCurrentUser();

        if(incomeSourceRepository.existsByUserIdAndName(user.getId(), request.getName())){
            throw new IncomeSourceAlreadyExistsException("income source already exists.");
        }
        IncomeSource incomeSource = incomeSourceMapper.toEntity(request);
        incomeSource.setUser(user);

        IncomeSource savedIncomeSource = incomeSourceRepository.save(incomeSource);
        return incomeSourceMapper.toResponse(savedIncomeSource);
    }

    @Transactional(readOnly = true)
    public List<IncomeSourceResponseDto> getAllIncomeSources(){
        User user = getCurrentUser();

        List<IncomeSource> incomeSources = incomeSourceRepository.findByUserIdOrderByNameAsc(user.getId());

        return incomeSources.stream()
                .map(incomeSourceMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public IncomeSourceResponseDto getIncomeSourceById(Long id){
        User user = getCurrentUser();
        IncomeSource incomeSource = incomeSourceRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(()-> new IncomeSourceNotFoundException("Income source not found."));

        return incomeSourceMapper.toResponse(incomeSource);
    }

    @Transactional
    public IncomeSourceResponseDto updateIncomeSource(Long id,CreateIncomeSourceRequestDto request){
        User user = getCurrentUser();

        IncomeSource incomeSource = incomeSourceRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(()-> new IncomeSourceNotFoundException("Income source not found."));


        if(incomeSourceRepository.existsByUserIdAndNameAndIdNot(user.getId(), request.getName(),id)){
            throw new IncomeSourceAlreadyExistsException("Income source already exists.");
        }

        incomeSource.setName(request.getName());
        incomeSource.setDescription(request.getDescription());

        IncomeSource updatedIncomeSource = incomeSourceRepository.save(incomeSource);

        return incomeSourceMapper.toResponse(updatedIncomeSource);
    }

    @Transactional
    public void deleteIncomeSource(Long id){
        User user = getCurrentUser();

        IncomeSource incomeSource = incomeSourceRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(()-> new IncomeSourceNotFoundException("Income source not found."));

        if(incomeRepository.existsByIncomeSourceId(id)){
            throw new IncomeSourceInUseException("Income source cannot be deleted because it is used by income records.");
        }

        incomeSourceRepository.delete(incomeSource);
    }
}
