
package com.healthcare.hospitalmanagement.controller;

import com.healthcare.hospitalmanagement.entity.staff;
import com.healthcare.hospitalmanagement.service.staffService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/staff")
@RequiredArgsConstructor

public class staffController {

    private final staffService Controller;

    @GetMapping("/getall")
    public List<staff> getall() {
        return Controller.getall();
    }

    @GetMapping("/getbyid/{id}")
    public staff getbyid(@PathVariable Long id) {
        return Controller.getbyId(id);
    }

    @PostMapping("add")
    public staff add(@RequestBody staff data) {
        return Controller.add(data);
    }

    @PutMapping("/update/{id}")
    public staff update(@RequestBody staff new_data, @PathVariable Long id) {
        return Controller.update(id, new_data);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id) {
        Controller.delete(id);
    }
}
