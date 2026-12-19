package com.naveens.finora.dashboard.controller;

import com.naveens.finora.common.response.ApiResponse;
import com.naveens.finora.dashboard.dto.DashboardResponseDto;
import com.naveens.finora.dashboard.service.DashboardService;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Validated
@RestController
@RequestMapping("/api/v1/dashboard")
@RequiredArgsConstructor
public class DashboardController {
    private final DashboardService dashboardService;

    @GetMapping
    public ResponseEntity<ApiResponse<DashboardResponseDto>> getDashBoard(
            @RequestParam
            @Min(value = 1, message = "Month must be between 1 and 12.")
            @Max(value = 12, message = "Month must be between 1 and 12.")
            Integer month,

            @RequestParam
            @Min(value = 1, message = "Year must be greater than 0.")
            Integer year
    ){
        DashboardResponseDto dashboard = dashboardService.getDashboard(month, year);

        ApiResponse<DashboardResponseDto> response =
                ApiResponse.<DashboardResponseDto>builder()
                        .success(true)
                        .message("Dashboard retrieved successfully.")
                        .data(dashboard)
                        .build();
        return ResponseEntity.ok(response);
    }
}
