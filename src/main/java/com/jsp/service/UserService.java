package com.jsp.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.jsp.dao.TaskDao;
import com.jsp.dao.UserDao;
import com.jsp.entity.Task;
import com.jsp.entity.User;
import com.jsp.exceptionClasses.ResourceNotFoundException;
import com.jsp.responseStructure.ResponseStructure;

@Service
public class UserService {
	@Autowired
	private UserDao userDao;

	@Autowired
	private TaskDao taskDao;

	public ResponseEntity<ResponseStructure<User>> saveUser(User user) {
		User savedUser = userDao.saveUser(user);
		ResponseStructure<User> structure = new ResponseStructure<>(HttpStatus.CREATED.value(),
				"User saved successfully.", savedUser);
		return new ResponseEntity<>(structure, HttpStatus.CREATED);
	}

	public ResponseEntity<ResponseStructure<List<User>>> getAllUsers() {
		List<User> users = userDao.getAllUser();

		if (users.size() == 0) {
			throw new ResourceNotFoundException("User", "No users present in the database table.");
		}
		ResponseStructure<List<User>> structure = new ResponseStructure<>(HttpStatus.OK.value(),
				"All tasks found successfully.", users);
		return new ResponseEntity<>(structure, HttpStatus.OK);
	}

	public ResponseEntity<ResponseStructure<List<Task>>> getAllTasksByUserId(int userId) {
		Optional<User> optional = userDao.findById(userId);

		if (optional.isPresent()) {
			List<Task> tasks = taskDao.findByUserId(userId);
			if (tasks.isEmpty()) {
				throw new ResourceNotFoundException("Task", "No tasks found for user id : " + userId);
			}
			ResponseStructure<List<Task>> structure = new ResponseStructure<>(HttpStatus.OK.value(),
					"Task fetched successfully.", tasks);
			return new ResponseEntity<>(structure, HttpStatus.OK);
		} else {
			throw new ResourceNotFoundException("User", "User not found with ID : " + userId);
		}
	}

	public ResponseEntity<ResponseStructure<Task>> updateTaskForUser(int userId, int taskId, Task updatedTask) {
		Optional<User> optionalUser = userDao.findById(userId);

		if (optionalUser.isEmpty()) {
			throw new ResourceNotFoundException("User", "User not found with ID : " + userId);
		}

		Optional<Task> optionalTask = taskDao.findById(taskId);
		if (optionalTask.isPresent()) {
			Task existingTask = optionalTask.get();

			if (existingTask.getUser().getId() != userId) {
				ResponseStructure<Task> structure = new ResponseStructure<Task>(HttpStatus.BAD_REQUEST.value(),
						"This task doesn't belong to the user", null);
				return new ResponseEntity<>(structure, HttpStatus.BAD_REQUEST);
			}

			// update fields
			existingTask.setTitle(updatedTask.getTitle());
			existingTask.setDescription(updatedTask.getDescription());
			existingTask.setStatus(updatedTask.getStatus());
			existingTask.setUpdatedAt(LocalDateTime.now());

			Task saveTask = taskDao.saveTask(existingTask);

			ResponseStructure<Task> structure = new ResponseStructure<Task>(HttpStatus.OK.value(),
					"Task updated successfully.", saveTask);
			return new ResponseEntity<>(structure, HttpStatus.OK);
		} else {
			throw new ResourceNotFoundException("Task", "Task not found with ID : " + taskId);
		}
	}

	public ResponseEntity<ResponseStructure<Task>> deleteTaskForUser(int userId, int taskId) {
		Optional<User> optionalUser = userDao.findById(userId);

		if (optionalUser.isEmpty()) {
			throw new ResourceNotFoundException("User", "User with ID " + userId + " not found.");
		}

		Optional<Task> optionalTask = taskDao.findById(taskId);

		if (optionalTask.isPresent()) {
			Task task = optionalTask.get();

			if (task.getUser().getId() != userId) {
				ResponseStructure<Task> structure = new ResponseStructure<Task>(HttpStatus.BAD_REQUEST.value(),
						"This task does not belong to the given user", null);
				return new ResponseEntity<>(structure, HttpStatus.BAD_REQUEST);
			}

			taskDao.deleteById(taskId);

			ResponseStructure<Task> structure = new ResponseStructure<Task>(HttpStatus.OK.value(),
					"Task deleted successfully for user Id : " + userId, task);

			return new ResponseEntity<>(structure, HttpStatus.OK);
		} else {
			throw new ResourceNotFoundException("Task", "Task not found with ID: " + taskId);
		}
	}

	public ResponseEntity<ResponseStructure<User>> deleteUser(int id) {
		Optional<User> optional = userDao.findById(id);

		if (optional.isEmpty()) {
			throw new ResourceNotFoundException("User", "User with ID " + id + " not found.");
		}

		User user = optional.get();
		userDao.deleteUser(id);
		ResponseStructure<User> structure = new ResponseStructure<>(HttpStatus.OK.value(), "User Deleted Successfully.",
				user);
		return new ResponseEntity<>(structure, HttpStatus.OK);
	}

	public ResponseEntity<ResponseStructure<Task>> addTaskToUser(int userId, Task task) {
		Optional<User> optional = userDao.findById(userId);

		if (optional.isPresent()) {
			User user = optional.get();
			task.setUser(user);
			task.setCreatedAt(LocalDateTime.now());
			task.setUpdatedAt(LocalDateTime.now());

			Task saveTask = taskDao.saveTask(task);

			ResponseStructure<Task> structure = new ResponseStructure<Task>(HttpStatus.CREATED.value(),
					"Task successfully added for the user id : " + userId, saveTask);
			return new ResponseEntity<>(structure, HttpStatus.CREATED);
		} else {
			throw new ResourceNotFoundException("User", "User not found with ID: " + userId);
		}
	}

	public ResponseEntity<ResponseStructure<User>> getById(int id) {
		Optional<User> optional = userDao.findById(id);

		if (optional.isEmpty()) {
			throw new ResourceNotFoundException("User", "User not found with ID: " + id);
		}

		User user = optional.get();
		ResponseStructure<User> structure = new ResponseStructure<User>(HttpStatus.OK.value(),
				"User found successfully.", user);
		return new ResponseEntity<>(structure, HttpStatus.OK);
	}
}
