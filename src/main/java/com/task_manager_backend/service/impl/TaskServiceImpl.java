package com.task_manager_backend.service.impl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.task_manager_backend.dto.TaskDTO;
import com.task_manager_backend.entity.Task;
import com.task_manager_backend.repository.TaskRepository;
import com.task_manager_backend.service.TaskService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {
	
	private final TaskRepository taskRepository;

	@Override
	public TaskDTO createTask(TaskDTO dto) {
		
		Task task = Task.builder()
				.title(dto.getTitle())
				.completed(dto.isCompleted())
				.build();
		
		Task saved = taskRepository.save(task);
		
		return new TaskDTO(saved.getId(), saved.getTitle(), saved.isCompleted());
	}

	@Override
	public List<TaskDTO> getAllTasks() {
		List<TaskDTO> dto = taskRepository.findAll()
				.stream()
				.map(t -> new TaskDTO(t.getId(), t.getTitle(), t.isCompleted()))
				.collect(Collectors.toList());
		return dto;
	}
	
	public TaskDTO findById(Long id) {
		Optional<Task> task = taskRepository.findById(id);
		Task newTask = task.get();
		return new TaskDTO(newTask.getId(), newTask.getTitle(), newTask.isCompleted());
	}

	@Override
	public void deleteById(Long id) {
		if(!taskRepository.existsById(id)) {
			throw new RuntimeException();
		}
		taskRepository.deleteById(id);
	}

}
