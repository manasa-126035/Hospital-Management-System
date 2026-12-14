
package com.healthcare.hospitalmanagement.service;

import com.healthcare.hospitalmanagement.entity.billing;
import com.healthcare.hospitalmanagement.repository.billingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class billingService {

    private final billingRepository Service;

    public billing getbyId(Long id) {
        return Service.findById(id)
                .orElseThrow(() -> new RuntimeException("Id Not Found"));
    }

    public List<billing> getall() {
        return Service.findAll();
    }

    public billing add(billing data) {
        return Service.save(data);
    }

    public billing update(Long id, billing new_data) {

        billing old_id = Service.findById(id)
                .orElseThrow(() -> new RuntimeException("Id Not Found"));

        old_id.setBillCode(new_data.getBillCode());
        old_id.setPatientId(new_data.getPatientId());
        old_id.setDoctorId(new_data.getDoctorId());
        old_id.setConsultationFee(new_data.getConsultationFee());
        old_id.setMedicineCharges(new_data.getMedicineCharges());
        old_id.setTotalAmount(new_data.getTotalAmount());
        old_id.setPaymentMode(new_data.getPaymentMode());
        old_id.setPaymentStatus(new_data.getPaymentStatus());
        old_id.setPaymentDate(new_data.getPaymentDate());

        return Service.save(old_id);
    }

    public void delete(Long id) {
        Service.deleteById(id);
        System.out.println("Id has been Deleted " + id);
    }
}
