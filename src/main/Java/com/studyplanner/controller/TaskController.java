package com.studyplanner.controller;

import com.studyplanner.model.Task;
import com.studyplanner.dto.TaskDTO;
import com.studyplanner.service.TaskService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin
public class TaskController {

    @Autowired
    private TaskService service;

    @PostMapping
    public Task add(@RequestBody TaskDTO dto) {
        return service.create(dto);
    }
    @GetMapping
    public List<Task> getAll() {
        return service.getAll();
    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
    @GetMapping("/schedule")
    public Object generate(@RequestParam int hoursPerDay) {
        return service.generate(hoursPerDay);
    }
}