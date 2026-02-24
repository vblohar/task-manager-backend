package com.task_manager_backend.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.task_manager_backend.dto.TaskDTO;
import com.task_manager_backend.service.TaskService;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:5173", methods = {RequestMethod.POST, RequestMethod.GET, RequestMethod.DELETE})
public class TaskController {
	
	private final TaskService service;
	
	public TaskController(TaskService service) {
		this.service = service;
	}
	
	@PostMapping("/create")
	public TaskDTO create(@RequestBody TaskDTO dto) {
		return service.createTask(dto);
	}
	
	@GetMapping("/tasks")
	public List<TaskDTO> getAll() {
		return service.getAllTasks();
	}
	
	@DeleteMapping("/tasks/{id}")
    public void findById(@PathVariable Long id) {
        service.deleteById(id);
    }

}
