package com.jsp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.entity.Task;
import com.jsp.entity.User;
import com.jsp.responseStructure.ResponseStructure;
import com.jsp.service.UserService;

import jakarta.validation.Valid;

//@io.swagger.v3.oas.annotations.tags.Tag(name = "Users", description = "Manage users and their tasks")
@RestController
@RequestMapping("/api/users")
public class UserController {
	@Autowired
	private UserService service;

	@PostMapping
	public ResponseEntity<ResponseStructure<User>> saveUser(@Valid @RequestBody User user) {
		return service.saveUser(user);
	}

	@GetMapping
	public ResponseEntity<ResponseStructure<List<User>>> getAllUsers() {
		return service.getAllUsers();
	}

	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<User>> getById(@PathVariable int id) {
		return service.getById(id);
	}

	@GetMapping("/{userId}/tasks")
	public ResponseEntity<ResponseStructure<List<Task>>> getAllTasksByUserId(@PathVariable int userId) {
		return service.getAllTasksByUserId(userId);
	}

	@PutMapping("/{userId}/tasks/{taskId}")
	public ResponseEntity<ResponseStructure<Task>> updateTaskForUser(@PathVariable int userId, @PathVariable int taskId,
			@Valid @RequestBody Task updatedTask) {
		return service.updateTaskForUser(userId, taskId, updatedTask);
	}

	@DeleteMapping("/{userId}/tasks/{taskId}")
	public ResponseEntity<ResponseStructure<Task>> deleteTaskForUser(@PathVariable int userId,
			@PathVariable int taskId) {
		return service.deleteTaskForUser(userId, taskId);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<User>> deleteUser(@PathVariable int id) {
		return service.deleteUser(id);
	}

	@PostMapping("/{userId}/tasks")
	public ResponseEntity<ResponseStructure<Task>> addTaskToUser(@PathVariable int userId,
			@Valid @RequestBody Task task) {
		return service.addTaskToUser(userId, task);
	}
}
