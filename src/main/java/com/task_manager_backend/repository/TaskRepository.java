package com.task_manager_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.task_manager_backend.entity.Task;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

}
