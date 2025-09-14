package com.cjc.app.rest;

import java.util.Map;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.cjc.app.model.UserRegistration;
import com.cjc.app.service.UserRegistrationService;

@RestController
public class UserRegistrationController {

	@Autowired
	private UserRegistrationService userservice;
	
	@PostMapping(value = "/users")
	public ResponseEntity<UserRegistration> addUser(@Valid @RequestBody UserRegistration user){
		UserRegistration savedUser=userservice.saveUser(user);
		return new ResponseEntity<UserRegistration>(savedUser,HttpStatus.CREATED);
	}
	
	@PatchMapping(value = "/unlock")
	public ResponseEntity<UserRegistration> unlockUser(@RequestBody UserRegistration user){
		UserRegistration editUser=userservice.unlockAccount(user);
		return new ResponseEntity<UserRegistration>(editUser,HttpStatus.OK);
	}
	
	@GetMapping(value = "/countries")
	public Map<Integer, String> getCountries(){
		return userservice.loadCountries();
	}
	
	@GetMapping(value = "/states/{countryId}")
	public Map<Integer, String> getStates(@PathVariable Integer countryId){
		System.out.println("45******************");
		
		return userservice.loadStates(countryId);
	}
	
	@GetMapping(value = "/cities/{stateId}")
	public Map<Integer, String> getCities(@PathVariable Integer stateId){
		return userservice.loadCities(stateId);
	}
	
	@PatchMapping(value = "/login")
	public ResponseEntity<String> signInUser(@RequestBody UserRegistration user){
	boolean flag  =	userservice.signInUser(user);
	if(flag) {
		return new ResponseEntity<String>("Login Successfull...",HttpStatus.OK);
	}
	return new ResponseEntity<String>("Invalid Credentials Or AccountStatus UnLock......",HttpStatus.CONFLICT);
	}
	
	@PatchMapping(value = "/forgotPassword")
	public ResponseEntity<String> forgotPassword(@RequestBody UserRegistration user){
		String password=userservice.forgotPassword(user);
		return new ResponseEntity<String>(password,HttpStatus.OK);
	}
	
	
}
