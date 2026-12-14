
package com.healthcare.hospitalmanagement.controller;

import com.healthcare.hospitalmanagement.entity.department;
import com.healthcare.hospitalmanagement.service.departmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/department")
@RequiredArgsConstructor

public class departmentController {

    private final departmentService Controller;

    @GetMapping("/getall")
    public List<department> getall() {
        return Controller.getall();
    }

    @GetMapping("/getbyid/{id}")
    public department getbyid(@PathVariable Long id) {
        return Controller.getbyId(id);
    }

    @PostMapping("add")
    public department add(@RequestBody department data) {
        return Controller.add(data);
    }

    @PutMapping("/update/{id}")
    public department update(@RequestBody department new_data, @PathVariable Long id) {
        return Controller.update(id, new_data);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id) {
        Controller.delete(id);
    }
}
