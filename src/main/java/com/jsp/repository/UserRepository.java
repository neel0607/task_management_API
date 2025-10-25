package com.jsp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.entity.User;

public interface UserRepository extends JpaRepository<User, Integer> {

}
