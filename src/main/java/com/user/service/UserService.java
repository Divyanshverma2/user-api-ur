package com.user.service;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.user.model.User;
import com.user.repository.UserRepository;

@Service
public class UserService {
	@Autowired
	private UserRepository userRepository;

	public User saveData(User ur) {

		return userRepository.save(ur);
	}

	public Optional<User> getDataByid(Long id) {
	
		return userRepository.findById(id);
	}

	public List<User> getDataAll() {
		return userRepository.findAll();
	}

	public String deleteData(Long id) {
		userRepository.deleteById(id);
		return "delete successfully";
	}

	public User getData() {
		return ((UserService) userRepository).getData();
}

}
