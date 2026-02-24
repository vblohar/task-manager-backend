package com.task_manager_backend.service;

import java.util.List;

import com.task_manager_backend.dto.TaskDTO;

public interface TaskService {
	
	TaskDTO createTask(TaskDTO dto);
	
	List<TaskDTO> getAllTasks();
	
	TaskDTO findById(Long id);

	void deleteById(Long id);

}
