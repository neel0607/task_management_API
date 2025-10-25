package com.jsp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.entity.Tag;
import com.jsp.responseStructure.ResponseStructure;
import com.jsp.service.TagService;

import jakarta.validation.Valid;

@io.swagger.v3.oas.annotations.tags.Tag(name = "Tags", description = "Manage tags and assign them to tasks")
@RestController
@RequestMapping("/api/tags")
public class TagController {
	@Autowired
	private TagService service;

	@PostMapping
	public ResponseEntity<ResponseStructure<Tag>> saveTag(@Valid @RequestBody Tag tag) {
		return service.saveTag(tag);
	}

	@GetMapping
	public ResponseEntity<ResponseStructure<List<Tag>>> getAllTags() {
		return service.getAllTags();
	}
}
