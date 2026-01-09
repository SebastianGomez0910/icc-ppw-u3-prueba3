package com.company.vehicles.service;

import org.springframework.stereotype.Service;

import com.company.vehicles.repository.VehiculeRepository;

@Service
public class VehiculeService {

    private VehiculeRepository repository;

    public VehiculeService(VehiculeRepository repository){
        this.repository=repository;
    }

    
}
