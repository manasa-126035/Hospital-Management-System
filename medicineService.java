
package com.healthcare.hospitalmanagement.service;

import com.healthcare.hospitalmanagement.entity.medicine;
import com.healthcare.hospitalmanagement.repository.medicineRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class medicineService {

    private final medicineRepository Service;

    public medicine getbyId(Long id) {
        return Service.findById(id)
                .orElseThrow(() -> new RuntimeException("Id Not Found"));
    }

    public List<medicine> getall() {
        return Service.findAll();
    }

    public medicine add(medicine data) {
        return Service.save(data);
    }

    public medicine update(Long id, medicine new_data) {

        medicine old_id = Service.findById(id)
                .orElseThrow(() -> new RuntimeException("Id Not Found"));

        old_id.setMedicineCode(new_data.getMedicineCode());
        old_id.setMedicineName(new_data.getMedicineName());
        old_id.setCategory(new_data.getCategory());
        old_id.setManufacturer(new_data.getManufacturer());
        old_id.setPrice(new_data.getPrice());
        old_id.setQuantity(new_data.getQuantity());
        old_id.setExpiryDate(new_data.getExpiryDate());
        old_id.setDescription(new_data.getDescription());

        return Service.save(old_id);
    }

    public void delete(Long id) {
        Service.deleteById(id);
        System.out.println("Id has been Deleted " + id);
    }
}

