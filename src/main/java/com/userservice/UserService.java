package com.userservice;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class UserService {

	private final UserRepository repository;

	public UserService(UserRepository repository) {
		this.repository = repository;
	}

	public List<User> getAllUsers() {
		return repository.findAll();
	}

	public User getUserById(Long id) {
		return repository.findById(id).orElseThrow(() -> new UserNotFoundException(id));
	}

	public User createUser(User user) {
		if (user.getName() == null || user.getName().isBlank()) {
			throw new UserValidationException("User name cannot be empty.");
		}
		if (user.getEmail() == null || user.getEmail().isBlank()) {
			throw new UserValidationException("Email cannot be empty.");
		}
		return repository.save(user);
	}

	public User updateUser(Long id, User user) {
		if (!repository.existsById(id)) {
			throw new UserNotFoundException(id);
		}
		user.setId(id);
		return repository.save(user);
	}

	public void deleteUser(Long id) {
		if (!repository.existsById(id)) {
			throw new UserNotFoundException(id);
		}
		repository.deleteById(id);
	}
}
