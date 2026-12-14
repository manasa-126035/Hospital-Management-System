
package com.healthcare.hospitalmanagement.controller;

import com.healthcare.hospitalmanagement.entity.billing;
import com.healthcare.hospitalmanagement.service.billingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/billing")
@RequiredArgsConstructor

public class billingController {

    private final billingService Controller;

    @GetMapping("/getall")
    public List<billing> getall() {
        return Controller.getall();
    }

    @GetMapping("/getbyid/{id}")
    public billing getbyid(@PathVariable Long id) {
        return Controller.getbyId(id);
    }

    @PostMapping("add")
    public billing add(@RequestBody billing data) {
        return Controller.add(data);
    }

    @PutMapping("/update/{id}")
    public billing update(@RequestBody billing new_data, @PathVariable Long id) {
        return Controller.update(id, new_data);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id) {
        Controller.delete(id);
    }
}
