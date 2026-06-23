package com.devops.project1.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devops.project1.model.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {
    
}