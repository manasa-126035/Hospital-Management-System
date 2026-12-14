
package com.healthcare.hospitalmanagement.service;

import com.healthcare.hospitalmanagement.entity.doctor;
import com.healthcare.hospitalmanagement.repository.doctorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class doctorService {

    private final doctorRepository Service;

    public doctor getbyId(Long id) {
        return Service.findById(id)
                .orElseThrow(() -> new RuntimeException("Id Not Found"));
    }

    public List<doctor> getall() {
        return Service.findAll();
    }

    public doctor add(doctor data) {
        return Service.save(data);
    }

    public doctor update(Long id, doctor new_data) {

        doctor old_id = Service.findById(id)
                .orElseThrow(() -> new RuntimeException("Id Not Found"));

        old_id.setDoctorCode(new_data.getDoctorCode());
        old_id.setName(new_data.getName());
        old_id.setAge(new_data.getAge());
        old_id.setEmail(new_data.getEmail());
        old_id.setGender(new_data.getGender());
        old_id.setSpecialization(new_data.getSpecialization());
        old_id.setQualification(new_data.getQualification());
        old_id.setExperience(new_data.getExperience());
        old_id.setConsultationFee(new_data.getConsultationFee());
        old_id.setAadharNo(new_data.getAadharNo());

        return Service.save(old_id);
    }

    public void delete(Long id) {
        Service.deleteById(id);
        System.out.println("Id has been Deleted " + id);
    }
}

