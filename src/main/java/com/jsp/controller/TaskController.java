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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.entity.Task;
import com.jsp.responseStructure.ResponseStructure;
import com.jsp.service.TaskService;

import jakarta.validation.Valid;

@io.swagger.v3.oas.annotations.tags.Tag(name = "Tasks", description = "Operations related to task management")
@RestController
@RequestMapping("/api/tasks")
public class TaskController {
	@Autowired
	private TaskService service;

	@PostMapping
	public ResponseEntity<ResponseStructure<Task>> saveTask(@Valid @RequestBody Task task) {
		return service.saveTask(task);
	}

	// filter by status and tag name...
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Task>>> getAllTasks(@RequestParam(required = false) String status,
			@RequestParam(required = false) String tag) {
		return service.getAllFiltered(status, tag);
	}

	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Task>> getById(@PathVariable int id) {
		return service.getById(id);
	}

	@PutMapping("/{id}")
	public ResponseEntity<ResponseStructure<Task>> updateTask(@PathVariable int id,
			@Valid @RequestBody Task updatedTask) {
		return service.updateTask(id, updatedTask);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<Task>> deleteTask(@PathVariable int id) {
		return service.deleteTask(id);
	}

	@PostMapping("/{taskId}/tags/{tagId}")
	public ResponseEntity<ResponseStructure<Task>> addTagToTask(@PathVariable int taskId, @PathVariable int tagId) {
		return service.addTagToTask(taskId, tagId);
	}

	@DeleteMapping("/{taskId}/tags/{tagId}")
	public ResponseEntity<ResponseStructure<Task>> deleteTagFromTask(@PathVariable int taskId,
			@PathVariable int tagId) {
		return service.deleteTagFromTask(taskId, tagId);
	}
}
