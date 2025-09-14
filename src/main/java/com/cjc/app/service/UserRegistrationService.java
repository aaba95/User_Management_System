package com.cjc.app.service;

import java.util.Map;

import com.cjc.app.model.UserRegistration;

public interface UserRegistrationService {

	UserRegistration saveUser(UserRegistration user);

	Map<Integer, String> loadCountries();

	Map<Integer, String> loadStates(Integer countryid);

	Map<Integer, String> loadCities(Integer stateId);

	UserRegistration unlockAccount(UserRegistration user);

	boolean signInUser(UserRegistration user);

	String forgotPassword(UserRegistration user);

	

}
