package com.jsp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.entity.Tag;

public interface TagRepository extends JpaRepository<Tag, Integer> {

}
