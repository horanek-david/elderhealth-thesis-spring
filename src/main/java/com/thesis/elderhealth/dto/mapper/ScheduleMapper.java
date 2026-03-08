package com.thesis.elderhealth.dto.mapper;

import com.thesis.elderhealth.dto.ScheduleDTO;
import com.thesis.elderhealth.dto.ScheduleResponseDTO;

public class ScheduleMapper {

    public static ScheduleResponseDTO toDto(Long id, ScheduleDTO schedule, String colour){
        return new ScheduleResponseDTO(id, schedule.getMedicineId(), schedule.getFromDate(), schedule.getToDate(),
                                        schedule.getAmount(), schedule.getDays(), schedule.getTimes(), colour);
    }
    
}
