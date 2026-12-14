package com.healthcare.hospitalmanagement.controller;



import com.healthcare.hospitalmanagement.entity.patient;
import com.healthcare.hospitalmanagement.service.patientService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/patient")
@RequiredArgsConstructor

public class patientController {
    private final patientService Controller;

    @GetMapping("/getall")
    public List<patient> getall() {
        return  Controller.getall();
    }

    @GetMapping("/getbyid/{id}")
    public patient getbyid(@PathVariable Long id) {
        return Controller.getbyId(id);
    }

    @PostMapping("add")
    public patient add(@RequestBody patient data) {
        return Controller.add(data);
    }

    @PutMapping("/update/{id}")
    public patient update(@RequestBody patient new_data, @PathVariable Long id) {
        return Controller.update(id, new_data);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id){
        Controller.delete(id);
    }
}

