package com.gym.Management.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TrainerConfig {
    @Bean
    public ModelMapper modelMapper(){
        return new ModelMapper();
    }
}
