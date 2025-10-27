package com.wyden.appusersts.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wyden.appusersts.entities.User;
import com.wyden.appusersts.services.UserService;

@RestController
@RequestMapping(value = "/users")
public class UserController {
	
	@Autowired
	UserService userService;
	
	@GetMapping
	public ResponseEntity<?> findAllUsers(){
		return userService.findAllUsers();
	}

	@GetMapping(value = "/idade/{idade}")
	public ResponseEntity<?> findAllUsersIdade(@PathVariable int idade){
		return userService.findAllUsersIdade(idade);
	}

	@GetMapping(value = "/{id}")
	public ResponseEntity<?> findByIdUser(@PathVariable Long id){
		return userService.findByIdUser(id);
	}
	
	@PostMapping
	public ResponseEntity<?> saveUser(@RequestBody User user){
		return userService.saveUser(user);
	}
	
	@PutMapping(value = "/{id}")
	public ResponseEntity<?> updateUser(@PathVariable Long id, @RequestBody User user){
		return userService.updateUser(id, user);
	}
	
	@DeleteMapping(value = "/{id}")
	public ResponseEntity<?> deleteByIdUser(@PathVariable Long id){
		return userService.deleteByIdUser(id);
	}
}