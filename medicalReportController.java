
package com.healthcare.hospitalmanagement.controller;

import com.healthcare.hospitalmanagement.entity.medicalReport;
import com.healthcare.hospitalmanagement.service.medicalReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/medicalReport")
@RequiredArgsConstructor

public class medicalReportController {

    private final medicalReportService Controller;

    @GetMapping("/getall")
    public List<medicalReport> getall() {
        return Controller.getall();
    }

    @GetMapping("/getbyid/{id}")
    public medicalReport getbyid(@PathVariable Long id) {
        return Controller.getbyId(id);
    }

    @PostMapping("add")
    public medicalReport add(@RequestBody medicalReport data) {
        return Controller.add(data);
    }

    @PutMapping("/update/{id}")
    public medicalReport update(@RequestBody medicalReport new_data, @PathVariable Long id) {
        return Controller.update(id, new_data);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id) {
        Controller.delete(id);
    }
}
