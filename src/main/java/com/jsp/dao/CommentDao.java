package com.jsp.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.jsp.entity.Comment;
import com.jsp.repository.CommentRepository;

import jakarta.validation.Valid;

@Repository
public class CommentDao {
	@Autowired
	private CommentRepository repo;

	public Comment save(@Valid Comment comment) {
		return repo.save(comment);
	}

	public List<Comment> findByTaskId(int taskId) {
		return repo.findByTaskId(taskId);
	}

}
