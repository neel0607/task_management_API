package com.jsp.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.jsp.entity.User;
import com.jsp.repository.UserRepository;

@Repository
public class UserDao {
	@Autowired
	private UserRepository repo;

	public User saveUser(User user) {
		return repo.save(user);
	}

	public Optional<User> findById(int userId) {
		return repo.findById(userId);
	}

	public void deleteUser(int id) {
		repo.deleteById(id);
	}

	public List<User> getAllUser() {
		return repo.findAll();
	}

}
