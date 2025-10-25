package com.jsp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.jsp.dao.CommentDao;
import com.jsp.dao.TaskDao;
import com.jsp.dao.UserDao;
import com.jsp.entity.Comment;
import com.jsp.entity.Task;
import com.jsp.entity.User;
import com.jsp.exceptionClasses.ResourceNotFoundException;
import com.jsp.responseStructure.ResponseStructure;

import jakarta.validation.Valid;

@Service
public class CommentService {
	@Autowired
	private CommentDao commentDao;

	@Autowired
	private UserDao userDao;

	@Autowired
	private TaskDao taskDao;

	public ResponseEntity<ResponseStructure<Comment>> addComment(int taskId, int userId, @Valid Comment comment) {
		Optional<User> optionalUser = userDao.findById(userId);
		Optional<Task> optionalTask = taskDao.findById(taskId);

		if (optionalTask.isEmpty()) {
			throw new ResourceNotFoundException("Task", "Task not found with id: " + taskId);
		}
		if (optionalUser.isEmpty()) {
			throw new ResourceNotFoundException("User", "User not found with id: " + userId);
		}

		comment.setTask(optionalTask.get());
		comment.setUser(optionalUser.get());

		Comment savedComment = commentDao.save(comment);

		ResponseStructure<Comment> structure = new ResponseStructure<Comment>(HttpStatus.CREATED.value(),
				"Comment added successfully", savedComment);
		return new ResponseEntity<>(structure, HttpStatus.CREATED);
	}

	public ResponseEntity<ResponseStructure<List<Comment>>> getAllCommentsForTask(int taskId) {
		Optional<Task> optional = taskDao.findById(taskId);

		if (optional.isEmpty()) {
			throw new ResourceNotFoundException("Task", "Task not found with id: " + taskId);
		}

		List<Comment> comments = commentDao.findByTaskId(taskId);
		ResponseStructure<List<Comment>> structure = new ResponseStructure<List<Comment>>(HttpStatus.OK.value(),
				"Comments fetched successfully.", comments);
		return new ResponseEntity<>(structure, HttpStatus.OK);
	}

}
