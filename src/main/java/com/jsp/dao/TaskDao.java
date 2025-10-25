package com.jsp.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.jsp.entity.Task;
import com.jsp.repository.TaskRepository;

@Repository
public class TaskDao {
	@Autowired
	private TaskRepository repo;

	public Task saveTask(Task task) {
		return repo.save(task);
	}

	public List<Task> findByUserId(int userId) {
		return repo.findByUserId(userId);
	}

	public Optional<Task> findById(int taskId) {
		return repo.findById(taskId);
	}

	public void deleteById(int taskId) {
		repo.deleteById(taskId);
	}

	public List<Task> getAll() {
		return repo.findAll();
	}

}
