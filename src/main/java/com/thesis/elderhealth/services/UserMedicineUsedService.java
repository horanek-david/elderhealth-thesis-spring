package com.thesis.elderhealth.services;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.thesis.elderhealth.dto.ScheduleResponseDTO;
import com.thesis.elderhealth.dto.TimesDTO;
import com.thesis.elderhealth.models.Medicine;
import com.thesis.elderhealth.models.User;
import com.thesis.elderhealth.models.UserMedicine;
import com.thesis.elderhealth.models.UserMedicineUsed;
import com.thesis.elderhealth.repository.MedicineRepository;
import com.thesis.elderhealth.repository.UserMedicineRepository;
import com.thesis.elderhealth.repository.UserMedicineUsedRepository;
import com.thesis.elderhealth.repository.UserRepository;

@Service
public class UserMedicineUsedService {
    
    private final UserMedicineUsedRepository userMedicineUsedRepository;
    private final UserRepository userRepository;
    private final UserMedicineRepository userMedicineRepository;
    private final MedicineRepository medicineRepository;

    public UserMedicineUsedService(UserMedicineUsedRepository userMedicineUsedRepository, UserRepository userRepository, 
                    UserMedicineRepository userMedicineRepository, MedicineRepository medicineRepository){
        this.userMedicineUsedRepository = userMedicineUsedRepository;
        this.userRepository = userRepository;
        this.userMedicineRepository = userMedicineRepository;
        this.medicineRepository = medicineRepository;
    }

    public UserMedicineUsed addSchedule(UserMedicineUsed umUsed){
        return userMedicineUsedRepository.save(umUsed);
    }

    public List<ScheduleResponseDTO> getAllMedicineOfUser(String userName){
        User user = userRepository.findByUserName(userName).orElseThrow(() -> new RuntimeException("User not found"));
        List<UserMedicine> userMedicines = userMedicineRepository.findAllByUserId(user.getId());


        List<ScheduleResponseDTO> scheduleResponses = new ArrayList<>();

        for(UserMedicine uMedicine : userMedicines){
            ScheduleResponseDTO scheduleResponseDTO = new ScheduleResponseDTO();
            scheduleResponseDTO.setId(uMedicine.getId());
            scheduleResponseDTO.setMedicineId(uMedicine.getMedicineId());
            scheduleResponseDTO.setFromDate(uMedicine.getFromDate());
            scheduleResponseDTO.setToDate(uMedicine.getToDate());
            scheduleResponseDTO.setColour(uMedicine.getColour());

            Set<Integer> dayTakens = new HashSet<>();
            Set<Integer> hourTakens = new HashSet<>();
            List<UserMedicineUsed> userMedicinesUsed = userMedicineUsedRepository.findAllByUmId(uMedicine.getId());
            List<TimesDTO> timesDTO = new ArrayList<>();

            if (userMedicinesUsed.size() > 0)
                scheduleResponseDTO.setAmount(userMedicinesUsed.get(0).getAmount());

            for(UserMedicineUsed userMedicineUsed : userMedicinesUsed){
                dayTakens.add(userMedicineUsed.getDayTaken());
                hourTakens.add(userMedicineUsed.getHourTaken());
            }

            for(Integer dayTaken: dayTakens){
                if(dayTaken == 1) scheduleResponseDTO.getDays().setMonday(true);
                if(dayTaken == 2) scheduleResponseDTO.getDays().setTuesday(true);
                if(dayTaken == 3) scheduleResponseDTO.getDays().setWednesday(true);
                if(dayTaken == 4) scheduleResponseDTO.getDays().setThursday(true);
                if(dayTaken == 5) scheduleResponseDTO.getDays().setFriday(true);
                if(dayTaken == 6) scheduleResponseDTO.getDays().setSaturday(true);
                if(dayTaken == 7) scheduleResponseDTO.getDays().setSunday(true);
            }

            for(Integer hourTaken: hourTakens){
                timesDTO.add(new TimesDTO(hourTaken, 0));
            }

            scheduleResponseDTO.setTimes(timesDTO);
            Medicine medicine = medicineRepository.findById(uMedicine.getMedicineId()).get();
            scheduleResponseDTO.setMedicineName(medicine.getName());
            scheduleResponses.add(scheduleResponseDTO);
        }

        return scheduleResponses;
    }

}
