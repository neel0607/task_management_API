package com.jsp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.jsp.dao.TagDao;
import com.jsp.entity.Tag;
import com.jsp.exceptionClasses.ResourceNotFoundException;
import com.jsp.responseStructure.ResponseStructure;

@Service
public class TagService {
	@Autowired
	private TagDao dao;

	public ResponseEntity<ResponseStructure<Tag>> saveTag(Tag tag) {
		Tag savedTag = dao.saveTag(tag);
		ResponseStructure<Tag> structure = new ResponseStructure<>();
		structure.setStatusCode(HttpStatus.CREATED.value());
		structure.setMessage("Tag saved successfully.");
		structure.setData(savedTag);
		return new ResponseEntity<>(structure, HttpStatus.OK);
	}

	public ResponseEntity<ResponseStructure<List<Tag>>> getAllTags() {
		List<Tag> all = dao.getAllTags();

		if (all.size() == 0) {
			throw new ResourceNotFoundException("Tag", "No data present in the database table.");
		}
		ResponseStructure<List<Tag>> structure = new ResponseStructure<List<Tag>>(HttpStatus.OK.value(),
				"All tags found", all);
		return new ResponseEntity<>(structure, HttpStatus.OK);
	}

}
