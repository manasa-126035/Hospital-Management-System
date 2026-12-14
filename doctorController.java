
package com.healthcare.hospitalmanagement.controller;

import com.healthcare.hospitalmanagement.entity.doctor;
import com.healthcare.hospitalmanagement.service.doctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/doctor")
@RequiredArgsConstructor

public class doctorController {

    private final doctorService Controller;

    @GetMapping("/getall")
    public List<doctor> getall() {
        return Controller.getall();
    }

    @GetMapping("/getbyid/{id}")
    public doctor getbyid(@PathVariable Long id) {
        return Controller.getbyId(id);
    }

    @PostMapping("add")
    public doctor add(@RequestBody doctor data) {
        return Controller.add(data);
    }

    @PutMapping("/update/{id}")
    public doctor update(@RequestBody doctor new_data, @PathVariable Long id) {
        return Controller.update(id, new_data);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id) {
        Controller.delete(id);
    }
}

