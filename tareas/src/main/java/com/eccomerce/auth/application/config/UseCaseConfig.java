package com.eccomerce.auth.application.config;

import com.eccomerce.auth.domain.model.gateway.TareaGateway;
import com.eccomerce.auth.domain.usecase.TareaUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseConfig {

    @Bean
    public TareaUseCase tareaUseCase(TareaGateway tareaGateway) {
        return new TareaUseCase(tareaGateway);
    }
}
