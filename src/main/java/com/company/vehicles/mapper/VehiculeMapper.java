package com.company.vehicles.mapper;

import com.company.vehicles.dto.VehiculeResponseDto;
import com.company.vehicles.entity.Vehicule;

public class VehiculeMapper {
    
    public static Vehicule toEntity(long id, String brand, String model, Double price, Integer stock, String deleted){
        return new  Vehicule(id, brand, model, price, stock, deleted);
    }

    public static VehiculeResponseDto toResponse(Vehicule vehicule){
        VehiculeResponseDto dto = new VehiculeResponseDto();{
            dto.id=vehicule.getId();
            dto.brand=vehicule.getBrand();
            dto.model=vehicule.getModel();
            dto.price=vehicule.getPrice();
            dto.stock=vehicule.getStock();

            return dto;
        }
    }
}
