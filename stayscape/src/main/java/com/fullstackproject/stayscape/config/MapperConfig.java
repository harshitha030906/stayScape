package com.fullstackproject.stayscape.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MapperConfig {
    @Bean
    public ModelMapper ModelMapperConfig(){
        ModelMapper mapper = new ModelMapper();
        return mapper;
    }
}
