package com.naveens.finora.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.web.config.PageableHandlerMethodArgumentResolverCustomizer;

@Configuration
public class PaginationConfig {
    @Bean
    public PageableHandlerMethodArgumentResolverCustomizer PageableCustomizer(){
        return resolver -> {
            resolver.setMaxPageSize(50);
            resolver.setFallbackPageable(
                    org.springframework.data.domain.PageRequest.of(0, 10)
            );
        };
    }
}
