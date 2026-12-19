package com.naveens.finora.config;

import com.naveens.finora.exception.InvalidSortParameterException;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.Map;
import java.util.Set;

@Configuration
@RequiredArgsConstructor
public class SortConfig  implements WebMvcConfigurer {

    private final SortValidationInterceptor sortValidationInterceptor;

    public void addInterceptors(InterceptorRegistry registry){
        registry.addInterceptor(sortValidationInterceptor);
    }

}
