package com.naveens.finora.exception;

import com.naveens.finora.common.response.ApiResponse;
import jakarta.validation.ConstraintViolationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> handleGlobalException(Exception e){

        log.error("Unexpected server error", e);

        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(buildErrorResponse("An unexpected error occurred"));
    }

    @ExceptionHandler(EmailAlreadyExistsException.class)
    public ResponseEntity<ApiResponse<Void>> handleEmailAlreadyExists(
            EmailAlreadyExistsException e){

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(buildErrorResponse(e.getMessage()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Void>> handleValidException(MethodArgumentNotValidException e){

        List<String> errors = e.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getField() + ": "+ error.getDefaultMessage())
                .toList();

        ApiResponse<Void> response =
                ApiResponse.<Void>builder()
                        .success(false)
                        .message("Validation failed")
                        .errors(errors)
                        .build();

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(response);
    }

    @ExceptionHandler(CategoryAlreadyExistsException.class)
    public ResponseEntity<ApiResponse<Void>> handleCategoryAlreadyExistsException(CategoryAlreadyExistsException e){

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(buildErrorResponse(e.getMessage()));
    }

    @ExceptionHandler(CategoryNotFoundException.class)
    public ResponseEntity<ApiResponse<Void>> handleCategoryNotFoundException(CategoryNotFoundException e){

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(buildErrorResponse(e.getMessage()));
    }
    @ExceptionHandler(IncomeSourceAlreadyExistsException.class)
    public ResponseEntity<ApiResponse<Void>> handleIncomeSourceAlreadyExistsException(IncomeSourceAlreadyExistsException e){

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(buildErrorResponse(e.getMessage()));
    }

    @ExceptionHandler(IncomeSourceNotFoundException.class)
    public ResponseEntity<ApiResponse<Void>> handleIncomeSourceNotFoundException(IncomeSourceNotFoundException e){

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(buildErrorResponse(e.getMessage()));
    }

    @ExceptionHandler(IncomeNotFoundException.class)
    public ResponseEntity<ApiResponse<Void>> handleIncomeNotFoundException(IncomeNotFoundException e){

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(buildErrorResponse(e.getMessage()));
    }

    @ExceptionHandler(ExpenseNotFoundException.class)
    public ResponseEntity<ApiResponse<Void>> handleExpenseNotFoundException(ExpenseNotFoundException e){

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(buildErrorResponse(e.getMessage()));

    }

    @ExceptionHandler(BudgetAlreadyExistsException.class)
    public ResponseEntity<ApiResponse<Void>> handleBudgetAlreadyExistsException(BudgetAlreadyExistsException e){

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(buildErrorResponse(e.getMessage()));
    }

    @ExceptionHandler(BudgetNotFoundException.class)
    public ResponseEntity<ApiResponse<Void>> handleBudgetNotFoundException(BudgetNotFoundException e){

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(buildErrorResponse(e.getMessage()));
    }

    @ExceptionHandler(InvalidCredentialsException.class)
    public ResponseEntity<ApiResponse<Void>> handleInvalidCredentialsException(InvalidCredentialsException e){
        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body(buildErrorResponse(e.getMessage()));
    }

    @ExceptionHandler(ConstraintViolationException.class)
        public ResponseEntity<ApiResponse<Void>> handleConstraintViolationException(
                ConstraintViolationException e
                ){
            List<String> errors = e.getConstraintViolations()
                    .stream()
                    .map(error -> error.getPropertyPath() + ": "+ error.getMessage())
                    .toList();

            ApiResponse<Void> response = ApiResponse.<Void>builder()
                    .success(false)
                    .message("Validation failed")
                    .data(null)
                    .errors(errors)
                    .build();

            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(response);
        }

    @ExceptionHandler( UnauthorizedException.class )
    private ResponseEntity<ApiResponse<Void>> handleUnauthorizedException(UnauthorizedException e){
        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body(buildErrorResponse(e.getMessage()));
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    private ResponseEntity<ApiResponse<Void>> handleResourceNotFoundException(ResourceNotFoundException e){
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(buildErrorResponse(e.getMessage()));
    }

    @ExceptionHandler(CategoryInUseException.class)
    private ResponseEntity<ApiResponse<Void>> handleCategoryInUseException(CategoryInUseException e){

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(buildErrorResponse(e.getMessage()));
    }

    @ExceptionHandler(IncomeSourceInUseException.class)
    private ResponseEntity<ApiResponse<Void>> handleIncomeSourceInUseException(IncomeSourceInUseException e){
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(buildErrorResponse(e.getMessage()));
    }

    @ExceptionHandler(InvalidSortParameterException.class)
    private ResponseEntity<ApiResponse<Void>> handleInvalidSortParameterException(InvalidSortParameterException e){
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(buildErrorResponse(e.getMessage()));
    }

    @ExceptionHandler(InvalidDateRangeException.class)
    private ResponseEntity<ApiResponse<Void>> handleInvalidDateRangeException(InvalidDateRangeException e){
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(buildErrorResponse(e.getMessage()));
    }

    @ExceptionHandler(InvalidBudgetFilterException.class)
    private ResponseEntity<ApiResponse<Void>> handleInvalidBudgetFilterException(InvalidBudgetFilterException e){
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(buildErrorResponse(e.getMessage()));
    }

    private ApiResponse<Void> buildErrorResponse(String message){
        return ApiResponse.<Void>builder()
                .success(false)
                .message(message)
                .data(null)
                .errors(null)
                .build();
    }
 }
