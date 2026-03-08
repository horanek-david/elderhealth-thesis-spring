package com.thesis.elderhealth.services;

import java.sql.Date;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

import org.springframework.stereotype.Service;

import com.thesis.elderhealth.dto.MedicineDTO;
import com.thesis.elderhealth.dto.mapper.MedicineMapper;
import com.thesis.elderhealth.models.Medicine;
import com.thesis.elderhealth.models.User;
import com.thesis.elderhealth.models.UserMedicine;
import com.thesis.elderhealth.repository.MedicineRepository;
import com.thesis.elderhealth.repository.UserMedicineRepository;
import com.thesis.elderhealth.repository.UserRepository;

@Service
public class UserMedicineService {
    
    private final UserMedicineRepository userMedicineRepository;
    private final UserRepository userRepository;
    private final MedicineRepository medicineRepository;

    public UserMedicineService(UserMedicineRepository userMedicineRepository, UserRepository userRepository, MedicineRepository medicineRepository){
        this.userMedicineRepository = userMedicineRepository;
        this.userRepository = userRepository;
        this.medicineRepository = medicineRepository;
    }

    /**
     * Gets the current User from the SecurityContextHolder by the userName and creates a UserMedicine object with the User and Medicine ID.
     *
     * @param userName The User's unique login name.
     * @param medicineId The medicine's ID.
     * @return A UserMedicine object with the Medicine and User ID inside.
     */
    public UserMedicine addMedicineToUser(String userName, Long medicineId, Date fromDate, Date toDate){
        User user = userRepository.findByUserName(userName).orElseThrow(() -> new RuntimeException("User not found"));
        UserMedicine medicine = new UserMedicine(user.getId(), medicineId, fromDate, toDate, hexGenerate());
        userMedicineRepository.save(medicine);
        return medicine;
    }

    private String hexGenerate(){
        var rnd = ThreadLocalRandom.current();
        int r = rnd.nextInt(256), g = rnd.nextInt(256), b = rnd.nextInt(256);
        return String.format("#%02X%02X%02X", r, g, b);
    }

    /**
     * Gets the current User from the SecurityContextHolder by the userName and with the User's ID it returns a list of medicine ID that was paired with the User.
     * Returns back all the medicine by the list of IDs.
     *
     * @param userName The User's unique login name.
     * @return A List of MedicineDTO object.
     */
    public List<MedicineDTO> getAllMedicineOfUser(String userName){
        User user = userRepository.findByUserName(userName).orElseThrow(() -> new RuntimeException("User not found"));
        List<UserMedicine> userMedicines = userMedicineRepository.findAllByUserId(user.getId());
        List<Long> medicineIds = userMedicines.stream().map(UserMedicine::getMedicineId).toList();
        
        List<MedicineDTO> medicines = medicineIds.stream().map(id -> {
            Medicine medicine = medicineRepository.findById(id).get();
            return MedicineMapper.toDto(medicine);
        }).toList();

        return medicines;
    }

    public List<UserMedicine> getAllUserMedicine(String userName){
        User user = userRepository.findByUserName(userName).orElseThrow(() -> new RuntimeException("User not found"));
        List<UserMedicine> userMedicines = userMedicineRepository.findAllByUserId(user.getId());
        return userMedicines;
    }

    /**
     * Removes the UserMedicine object. Gets the medicineI it deletes the object.
     *
     * @param medicineId The medicine's ID.
     */
    public void removeMedicineFromUser(Long medicineId){
        userMedicineRepository.deleteById(medicineId);
    }

}
