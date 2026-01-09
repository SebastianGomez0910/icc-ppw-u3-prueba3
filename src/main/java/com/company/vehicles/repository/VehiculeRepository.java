package com.company.vehicles.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.company.vehicles.entity.Vehicule;

@Repository
public interface VehiculeRepository extends JpaRepository<Vehicule, Long>{

    boolean exexistsByBrand(String brand);
}