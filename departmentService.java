
package com.healthcare.hospitalmanagement.service;

import com.healthcare.hospitalmanagement.entity.department;
import com.healthcare.hospitalmanagement.repository.departmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class departmentService {

    private final departmentRepository Service;

    public department getbyId(Long id) {
        return Service.findById(id)
                .orElseThrow(() -> new RuntimeException("Id Not Found"));
    }

    public List<department> getall() {
        return Service.findAll();
    }

    public department add(department data) {
        return Service.save(data);
    }

    public department update(Long id, department new_data) {

        department old_id = Service.findById(id)
                .orElseThrow(() -> new RuntimeException("Id Not Found"));

        old_id.setDepartmentCode(new_data.getDepartmentCode());
        old_id.setDepartmentName(new_data.getDepartmentName());
        old_id.setDescription(new_data.getDescription());
        old_id.setLocation(new_data.getLocation());

        return Service.save(old_id);
    }

    public void delete(Long id) {
        Service.deleteById(id);
        System.out.println("Id has been Deleted " + id);
    }
}
