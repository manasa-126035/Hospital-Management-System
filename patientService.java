package com.healthcare.hospitalmanagement.service;



import com.healthcare.hospitalmanagement.entity.patient;
import com.healthcare.hospitalmanagement.repository.patientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
@RequiredArgsConstructor
public class patientService {
    private final patientRepository Service;
    public patient getbyId(Long id){
        return Service.findById(id).orElseThrow(()-> new RuntimeException("Id Not Found"));
    }
    public List<patient> getall(){
        return Service.findAll();
    }
    public patient add(patient data){
        return Service.save(data);
    }
    public patient update(Long id, patient new_data){
        patient old_id=Service.findById(id).orElseThrow(()-> new RuntimeException("Id Not Found"));

        old_id.setPatientCode(new_data.getPatientCode());
        old_id.setName(new_data.getName());
        old_id.setAge(new_data.getAge());
        old_id.setGender(new_data.getGender());
        old_id.setAadharNumber(new_data.getAadharNumber());
        old_id.setBloodGroup(new_data.getBloodGroup());
        old_id.setEmail(new_data.getEmail());
        old_id.setMobileNumber(new_data.getMobileNumber());

        return Service.save(old_id);
    }
    public void delete(Long id){
        Service.deleteById(id);
        System.out.println("Id has been Deleted"+id);
    }
}

