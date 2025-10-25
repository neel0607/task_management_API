package com.jsp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.entity.Comment;
import com.jsp.responseStructure.ResponseStructure;
import com.jsp.service.CommentService;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@Tag(name = "Comments", description = "Add and view comments on tasks")
@RestController
@RequestMapping("/api/tasks")
public class CommentController {
	@Autowired
	private CommentService service;

	@PostMapping("/{taskId}/comments")
	public ResponseEntity<ResponseStructure<Comment>> addCommentToTask(@PathVariable int taskId,
			@RequestParam int userId, @Valid @RequestBody Comment comment) {
		return service.addComment(taskId, userId, comment);
	}

	@GetMapping("{taskId}/comments")
	public ResponseEntity<ResponseStructure<List<Comment>>> getAllCommentsForTask(@PathVariable int taskId) {
		return service.getAllCommentsForTask(taskId);
	}

}
