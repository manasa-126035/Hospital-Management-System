
package com.healthcare.hospitalmanagement.service;

import com.healthcare.hospitalmanagement.entity.staff;
import com.healthcare.hospitalmanagement.repository.staffRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class staffService {

    private final staffRepository Service;

    public staff getbyId(Long id) {
        return Service.findById(id)
                .orElseThrow(() -> new RuntimeException("Id Not Found"));
    }

    public List<staff> getall() {
        return Service.findAll();
    }

    public staff add(staff data) {
        return Service.save(data);
    }

    public staff update(Long id, staff new_data) {

        staff old_id = Service.findById(id)
                .orElseThrow(() -> new RuntimeException("Id Not Found"));

        old_id.setStaffCode(new_data.getStaffCode());
        old_id.setName(new_data.getName());
        old_id.setAge(new_data.getAge());
        old_id.setGender(new_data.getGender());
        old_id.setEmail(new_data.getEmail());
        old_id.setPhoneNumber(new_data.getPhoneNumber());
        old_id.setRole(new_data.getRole());
        old_id.setSalary(new_data.getSalary());

        return Service.save(old_id);
    }

    public void delete(Long id) {
        Service.deleteById(id);
        System.out.println("Id has been Deleted " + id);
    }
}
