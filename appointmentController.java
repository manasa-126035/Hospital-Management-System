
package com.healthcare.hospitalmanagement.controller;

import com.healthcare.hospitalmanagement.entity.appointment;
import com.healthcare.hospitalmanagement.service.appointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/appointment")
@RequiredArgsConstructor

public class appointmentController {

    private final appointmentService Controller;

    @GetMapping("/getall")
    public List<appointment> getall() {
        return Controller.getall();
    }

    @GetMapping("/getbyid/{id}")
    public appointment getbyid(@PathVariable Long id) {
        return Controller.getbyId(id);
    }

    @PostMapping("add")
    public appointment add(@RequestBody appointment data) {
        return Controller.add(data);
    }

    @PutMapping("/update/{id}")
    public appointment update(@RequestBody appointment new_data, @PathVariable Long id) {
        return Controller.update(id, new_data);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id) {
        Controller.delete(id);
    }
}

