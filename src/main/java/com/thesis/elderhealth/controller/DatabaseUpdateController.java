package com.thesis.elderhealth.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.thesis.elderhealth.services.DatabaseUpdateService;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("/api/databaseupdate")
public class DatabaseUpdateController {
    
    private final DatabaseUpdateService databaseUpdateService;

    public DatabaseUpdateController(DatabaseUpdateService databaseUpdateService){
        this.databaseUpdateService = databaseUpdateService;
    }
    
    @GetMapping("/downloadcsv")
    public void getData(){
        databaseUpdateService.downloadMedicineCSV();
    }

}
