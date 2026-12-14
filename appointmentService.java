
package com.healthcare.hospitalmanagement.service;

import com.healthcare.hospitalmanagement.entity.appointment;
import com.healthcare.hospitalmanagement.repository.appointmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class appointmentService {

    private final appointmentRepository Service;

    public appointment getbyId(Long id) {
        return Service.findById(id)
                .orElseThrow(() -> new RuntimeException("Id Not Found"));
    }

    public List<appointment> getall() {
        return Service.findAll();
    }

    public appointment add(appointment data) {
        return Service.save(data);
    }

    public appointment update(Long id, appointment new_data) {

        appointment old_id = Service.findById(id)
                .orElseThrow(() -> new RuntimeException("Id Not Found"));

        old_id.setAppointmentCode(new_data.getAppointmentCode());
        old_id.setPatientId(new_data.getPatientId());
        old_id.setDoctorId(new_data.getDoctorId());
        old_id.setAppointmentDate(new_data.getAppointmentDate());
        old_id.setAppointmentTime(new_data.getAppointmentTime());
        old_id.setStatus(new_data.getStatus());
        old_id.setDescription(new_data.getDescription());

        return Service.save(old_id);
    }

    public void delete(Long id) {
        Service.deleteById(id);
        System.out.println("Id has been Deleted " + id);
    }
}
