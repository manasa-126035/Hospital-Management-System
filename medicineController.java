
package com.healthcare.hospitalmanagement.controller;

import com.healthcare.hospitalmanagement.entity.medicine;
import com.healthcare.hospitalmanagement.service.medicineService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/medicine")
@RequiredArgsConstructor

public class medicineController {

    private final medicineService Controller;

    @GetMapping("/getall")
    public List<medicine> getall() {
        return Controller.getall();
    }

    @GetMapping("/getbyid/{id}")
    public medicine getbyid(@PathVariable Long id) {
        return Controller.getbyId(id);
    }

    @PostMapping("add")
    public medicine add(@RequestBody medicine data) {
        return Controller.add(data);
    }

    @PutMapping("/update/{id}")
    public medicine update(@RequestBody medicine new_data, @PathVariable Long id) {
        return Controller.update(id, new_data);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id) {
        Controller.delete(id);
    }
}

