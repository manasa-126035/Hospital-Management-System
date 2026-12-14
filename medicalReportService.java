
package com.healthcare.hospitalmanagement.service;

import com.healthcare.hospitalmanagement.entity.medicalReport;
import com.healthcare.hospitalmanagement.repository.medicalReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class medicalReportService {

    private final medicalReportRepository Service;

    public medicalReport getbyId(Long id) {
        return Service.findById(id)
                .orElseThrow(() -> new RuntimeException("Id Not Found"));
    }

    public List<medicalReport> getall() {
        return Service.findAll();
    }

    public medicalReport add(medicalReport data) {
        return Service.save(data);
    }

    public medicalReport update(Long id, medicalReport new_data) {

        medicalReport old_id = Service.findById(id)
                .orElseThrow(() -> new RuntimeException("Id Not Found"));

        old_id.setReportCode(new_data.getReportCode());
        old_id.setPatientId(new_data.getPatientId());
        old_id.setDoctorId(new_data.getDoctorId());
        old_id.setReportName(new_data.getReportName());
        old_id.setReportType(new_data.getReportType());
        old_id.setTestDate(new_data.getTestDate());
        old_id.setResult(new_data.getResult());
        old_id.setRemarks(new_data.getRemarks());
        old_id.setReportStatus(new_data.getReportStatus());

        return Service.save(old_id);
    }

    public void delete(Long id) {
        Service.deleteById(id);
        System.out.println("Id has been Deleted " + id);
    }
}
