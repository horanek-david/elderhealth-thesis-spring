package com.thesis.elderhealth.dto.mapper;

import java.util.ArrayList;
import java.util.List;

import com.thesis.elderhealth.dto.InStockDTO;
import com.thesis.elderhealth.models.UserMedicineInStock;

public class InStockMapper {

    public static InStockDTO toDto(UserMedicineInStock umInStock){
        return new InStockDTO(umInStock.getId(), umInStock.getUmId(), umInStock.getAmount(), umInStock.getBatchId());
    }

    public static List<InStockDTO> toDto(List<UserMedicineInStock> umInStock){
        List<InStockDTO> dtos = new ArrayList<>();
        for(UserMedicineInStock item: umInStock){
            dtos.add(new InStockDTO(item.getId(), item.getUmId(), item.getAmount(), item.getBatchId()));
        }
        return dtos;
    }
    
}
