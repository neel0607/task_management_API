package com.jsp.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.jsp.dao.TagDao;
import com.jsp.dao.TaskDao;
import com.jsp.dao.UserDao;
import com.jsp.entity.Tag;
import com.jsp.entity.Task;
import com.jsp.entity.User;
import com.jsp.exceptionClasses.InvalidStatusException;
import com.jsp.exceptionClasses.ResourceNotFoundException;
import com.jsp.responseStructure.ResponseStructure;

@Service
public class TaskService {
	@Autowired
	private TaskDao dao;

	@Autowired
	private TagDao tagDao;

	@Autowired
	private UserDao userDao;

	public ResponseEntity<ResponseStructure<Task>> saveTask(Task task) {
		if (task.getUser() == null || task.getUser().getId() == null) {
			throw new ResourceNotFoundException("User", "User id must be provided when saving a task.");
		}

		Integer userId = task.getUser().getId();
		System.out.println("User ID from request: " + userId);

		Optional<User> optional = userDao.findById(userId);
		System.out.println("Result of userDao.findById(userId): " + optional);

		if (optional.isPresent()) {
			task.setUser(optional.get());
			task.setCreatedAt(LocalDateTime.now());
			task.setUpdatedAt(LocalDateTime.now());
			Task saveTask = dao.saveTask(task);

			ResponseStructure<Task> structure = new ResponseStructure<Task>(HttpStatus.CREATED.value(),
					"Task saved successfully.", saveTask);
			return new ResponseEntity<>(structure, HttpStatus.CREATED);
		} else {
			throw new ResourceNotFoundException("User", "No user present with ID: " + userId);
		}
	}

	public ResponseEntity<ResponseStructure<List<Task>>> getAllFiltered(String status, String tag) {
		List<Task> tasks = dao.getAll();

		// filter by status if provided...
		if (status != null && !status.isEmpty()) {
			try {
				Task.Status s = Task.Status.valueOf(status.toUpperCase());
				tasks = tasks.stream().filter(t -> t.getStatus() == s).collect(Collectors.toList());
			} catch (IllegalArgumentException e) {
				throw new InvalidStatusException("Invalid status value: " + status);
			}
		}

		// filter by tag if provided...
		if (tag != null && !tag.isEmpty()) {
			String tagLower = tag.toLowerCase();
			tasks = tasks.stream()
					.filter(t -> t.getTags().stream().anyMatch(tg -> tg.getTagName().equalsIgnoreCase(tagLower)))
					.collect(Collectors.toList());
		}

		if (tasks.size() == 0) {
			throw new ResourceNotFoundException("Task", "No task present in the database.");
		}

		ResponseStructure<List<Task>> structure = new ResponseStructure<List<Task>>(HttpStatus.OK.value(),
				"Filtered tasks fetched successfully.", tasks);
		return new ResponseEntity<>(structure, HttpStatus.OK);
	}

	public ResponseEntity<ResponseStructure<Task>> getById(int id) {
		Optional<Task> optional = dao.findById(id);

		if (optional.isPresent()) {
			Task task = optional.get();
			ResponseStructure<Task> structure = new ResponseStructure<Task>(HttpStatus.OK.value(),
					"Task found successfully.", task);
			return new ResponseEntity<>(structure, HttpStatus.OK);
		} else {
			throw new ResourceNotFoundException("Task", "Task not found with ID : " + id);
		}
	}

	public ResponseEntity<ResponseStructure<Task>> updateTask(int id, Task updatedTask) {
		Optional<Task> optional = dao.findById(id);

		if (optional.isEmpty()) {
			throw new ResourceNotFoundException("Task", "Task with not found with ID: " + id);
		}

		Task existingTask = optional.get();

		existingTask.setTitle(updatedTask.getTitle());
		existingTask.setDescription(updatedTask.getDescription());
		existingTask.setStatus(updatedTask.getStatus());
		existingTask.setUpdatedAt(LocalDateTime.now());

		Task saveTask = dao.saveTask(existingTask);
		ResponseStructure<Task> structure = new ResponseStructure<Task>(HttpStatus.OK.value(),
				"Task updated successfully.", saveTask);
		return new ResponseEntity<>(structure, HttpStatus.OK);
	}

	public ResponseEntity<ResponseStructure<Task>> deleteTask(int id) {
		Optional<Task> optional = dao.findById(id);

		if (optional.isEmpty()) {
			throw new ResourceNotFoundException("Task", "No task present in the given id: " + id);
		}

		Task task = optional.get();
		dao.deleteById(id);
		ResponseStructure<Task> structure = new ResponseStructure<Task>(HttpStatus.OK.value(),
				"Task deleted successfully.", task);
		return new ResponseEntity<>(structure, HttpStatus.OK);
	}

	public ResponseEntity<ResponseStructure<Task>> addTagToTask(int taskId, int tagId) {
		Optional<Task> task = dao.findById(taskId);
		Optional<Tag> tag = tagDao.findById(tagId);

		if (task.isEmpty()) {
			throw new ResourceNotFoundException("Task", "Task not found with id: " + taskId);
		}

		if (tag.isEmpty()) {
			throw new ResourceNotFoundException("Tag", "Tag not found with id: " + tagId);
		}

		Task existingTask = task.get();
		Tag existingTag = tag.get();

		existingTask.getTags().add(existingTag);
		Task savedTask = dao.saveTask(existingTask);

		ResponseStructure<Task> structure = new ResponseStructure<Task>(HttpStatus.OK.value(),
				"Tag added to task successfully", savedTask);
		return new ResponseEntity<>(structure, HttpStatus.OK);
	}

	public ResponseEntity<ResponseStructure<Task>> deleteTagFromTask(int taskId, int tagId) {
		Optional<Task> task = dao.findById(taskId);
		Optional<Tag> tag = tagDao.findById(tagId);

		if (task.isEmpty()) {
			throw new ResourceNotFoundException("Task", "Task not found with id: " + taskId);
		}

		if (tag.isEmpty()) {
			throw new ResourceNotFoundException("Tag", "Tag not found with id: " + tagId);
		}

		Task existingTask = task.get();
		Tag existingTag = tag.get();

		if (!existingTask.getTags().contains(existingTag)) {
			throw new ResourceNotFoundException("Tag", "This tag is not associated with the given task.");
		}

		existingTask.getTags().remove(existingTag);

		Task updatedTask = dao.saveTask(existingTask);

		ResponseStructure<Task> structure = new ResponseStructure<Task>(HttpStatus.OK.value(),
				"Tag removed from task successfully.", updatedTask);
		return new ResponseEntity<>(structure, HttpStatus.OK);
	}

}
