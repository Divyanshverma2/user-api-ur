package com.user.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.user.model.User;
import com.user.service.UserService;


@RestController
@RequestMapping("/user")
public class UserController {
	@Autowired
	private UserService userService;

	@PostMapping("/save")
	public User saveData(@RequestBody User ur) {
		return userService.saveData(ur);
	}
	@GetMapping("/getbyid")
	public User getUser(@RequestParam("id")Long id) {
	Optional<User>result=userService.getDataByid(id);
	User ur=null;
	if(result.isPresent()) {
		ur=result.get();
	}
	return ur;
	}
	@GetMapping("/all")
	public List<User>getDataAll(){
	List<User>result=userService.getDataAll();
	return result;
	}
	@PutMapping("/update")
	public String updateDate(@RequestBody User ur) {
	String result=null;
	Long id=ur.getId();
	if(id!=null) {
	userService.getDataAll();
	result="data update successfully";
	}
	return result;
	}

@DeleteMapping("/delete")
public String deleteUser(@RequestParam("id")Long id) {
	return userService.deleteData(id);
}	
}
