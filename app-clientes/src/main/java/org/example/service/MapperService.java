package org.example.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Produces;
import jakarta.inject.Named;
import org.modelmapper.ModelMapper;

@ApplicationScoped
public class MapperService {

    @Produces
    @ApplicationScoped
    @Named("clienteMapper")
    public ModelMapper mapper(){
        return new ModelMapper();
    }
}
