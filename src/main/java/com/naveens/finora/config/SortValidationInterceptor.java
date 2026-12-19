package com.naveens.finora.config;

import com.naveens.finora.exception.InvalidSortParameterException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.Map;
import java.util.Set;

@Component
public class SortValidationInterceptor  implements HandlerInterceptor {

    private static final Map<String, Set<String>> ALLOWED_SORT_FIELDS = Map.of(
            "/api/v1/expenses", Set.of("expenseDate", "amount", "createdAt"),
            "/api/v1/incomes", Set.of("receivedDate", "amount", "createdAt"),
            "/api/v1/budgets", Set.of("year", "month", "amount", "createdAt")
    );

    public boolean preHandle(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler
    ){
        String path = request.getServletPath();

        if(path.endsWith("/")){
            path = path.substring(0, path.length() - 1);
        }

        Set<String> allowedFields = ALLOWED_SORT_FIELDS.get(path);

        if(allowedFields == null){
            return true;
        }

        String[] sortParameters = request.getParameterValues("sort");

        if(sortParameters == null){
            return true;
        }

        for(String sortParameter : sortParameters){
            String[] parts = sortParameter.split(",");

            if(parts.length > 2){
                throw new InvalidSortParameterException("Invalid sort formet. Use field, asc or field, desc.");
            }

            String field = parts[0].trim();

            if(!allowedFields.contains(field)){
                throw new InvalidSortParameterException("Sorting by'" + field +"' is not allowed.");
            }
            if(parts.length == 2){
                String direction = parts[1].trim();

                if (!direction.equalsIgnoreCase("asc") && !direction.equalsIgnoreCase("desc")) {

                    throw new InvalidSortParameterException("Invalid sort direction. Use asc or desc.");
                }
            }

        }

        return true;
    }
}
