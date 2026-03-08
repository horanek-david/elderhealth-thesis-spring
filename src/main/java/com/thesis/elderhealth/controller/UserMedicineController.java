package com.thesis.elderhealth.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.thesis.elderhealth.dto.MedicineDTO;
import com.thesis.elderhealth.dto.ScheduleDTO;
import com.thesis.elderhealth.dto.ScheduleResponseDTO;
import com.thesis.elderhealth.dto.TimesDTO;
import com.thesis.elderhealth.dto.mapper.ScheduleMapper;
import com.thesis.elderhealth.models.UserMedicine;
import com.thesis.elderhealth.models.UserMedicineUsed;
import com.thesis.elderhealth.services.UserMedicineService;
import com.thesis.elderhealth.services.UserMedicineUsedService;

import java.util.List;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/usermedicine")
public class UserMedicineController {
    private final UserMedicineService userMedicineService;
    private final UserMedicineUsedService userMedicineUsedService;
    
    public UserMedicineController(UserMedicineService userMedicineService, UserMedicineUsedService userMedicineUsedService){
        this.userMedicineService = userMedicineService;
        this.userMedicineUsedService = userMedicineUsedService;
    }

    /**
     * Pair the given medicine with the currently logged in User.
     *
     * @param medicineId The medicine's ID we pair with the user.
     * @return A UserMedicine object with the Medicine and User ID inside.
     */
    @PostMapping("/")
    public ScheduleResponseDTO postAddMedicineToUser(@RequestBody ScheduleDTO schedule) {

        String userName = SecurityContextHolder.getContext().getAuthentication().getName();
        UserMedicine uMedicine = userMedicineService.addMedicineToUser(userName, schedule.getMedicineId(), schedule.getFromDate(), schedule.getToDate());

        for (TimesDTO time : schedule.getTimes()) {
            if (schedule.getDays().getMonday()) {
                UserMedicineUsed umUsed = new UserMedicineUsed(uMedicine.getId(), schedule.getAmount(), 1, time.getHour());
                userMedicineUsedService.addSchedule(umUsed);
            }

            if (schedule.getDays().getTuesday()) {
                UserMedicineUsed umUsed = new UserMedicineUsed(uMedicine.getId(), schedule.getAmount(), 2, time.getHour());
                userMedicineUsedService.addSchedule(umUsed);
            }

            if (schedule.getDays().getWednesday()) {
                UserMedicineUsed umUsed = new UserMedicineUsed(uMedicine.getId(), schedule.getAmount(), 3, time.getHour());
                userMedicineUsedService.addSchedule(umUsed);
            }

            if (schedule.getDays().getThursday()) {
                UserMedicineUsed umUsed = new UserMedicineUsed(uMedicine.getId(), schedule.getAmount(), 4, time.getHour());
                userMedicineUsedService.addSchedule(umUsed);
            }

            if (schedule.getDays().getFriday()) {
                UserMedicineUsed umUsed = new UserMedicineUsed(uMedicine.getId(), schedule.getAmount(), 5, time.getHour());
                userMedicineUsedService.addSchedule(umUsed);
            }

            if (schedule.getDays().getSaturday()) {
                UserMedicineUsed umUsed = new UserMedicineUsed(uMedicine.getId(), schedule.getAmount(), 6, time.getHour());
                userMedicineUsedService.addSchedule(umUsed);
            }

            if (schedule.getDays().getSunday()) {
                UserMedicineUsed umUsed = new UserMedicineUsed(uMedicine.getId(), schedule.getAmount(), 7, time.getHour());
                userMedicineUsedService.addSchedule(umUsed);
            }
        }

        ScheduleResponseDTO scheduleResponse = ScheduleMapper.toDto(uMedicine.getId(), schedule, uMedicine.getColour());

        return scheduleResponse;
    }

    /**
     * Return the medicines that was added to the currently logged in User.
     *
     * @return Returns a list of UserMedicine object.
     */
    @GetMapping("/")
    public List<MedicineDTO> getAllMedicineOfUser() {
        String userName = SecurityContextHolder.getContext().getAuthentication().getName();
        List<MedicineDTO> medicines = userMedicineService.getAllMedicineOfUser(userName);
        return medicines;
    }

    /**
     * Return the medicines that was added to the currently logged in User.
     *
     * @return Returns a list of UserMedicine object.
     */
    @GetMapping("/all")
    public List<ScheduleResponseDTO> getMedicinesOfUser() {
        String userName = SecurityContextHolder.getContext().getAuthentication().getName();
        List<ScheduleResponseDTO> scheduleResponse = userMedicineUsedService.getAllMedicineOfUser(userName);
        return scheduleResponse;
    }

    /**
     * Removes a medicine from the User.
     *
     * @param medicineId The medicine's ID we paired with the user.
     */
    @DeleteMapping("/{medicineId}")
    public void deleteMedicineFromUser(@PathVariable Long medicineId) {
        userMedicineService.removeMedicineFromUser(medicineId);
    }
    
}
