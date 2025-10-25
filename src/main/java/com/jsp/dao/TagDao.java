package com.jsp.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.jsp.entity.Tag;
import com.jsp.repository.TagRepository;

@Repository
public class TagDao {
	@Autowired
	private TagRepository repo;

	public Tag saveTag(Tag tag) {
		return repo.save(tag);
	}

	public List<Tag> getAllTags() {
		return repo.findAll();
	}

	public Optional<Tag> findById(int tagId) {
		return repo.findById(tagId);
	}

}
