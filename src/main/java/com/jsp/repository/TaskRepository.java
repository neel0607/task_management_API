package com.jsp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.entity.Task;

public interface TaskRepository extends JpaRepository<Task, Integer> {

	List<Task> findByUserId(int userId);

}
