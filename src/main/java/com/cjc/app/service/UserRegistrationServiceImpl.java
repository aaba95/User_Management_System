package com.cjc.app.service;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cjc.app.config.PasswordGenerate;
import com.cjc.app.exception.InvalidBirthdate;
import com.cjc.app.exception.UserAlreadyExistException;
import com.cjc.app.model.CityMasterEntity;
import com.cjc.app.model.CountryMasterEntity;
import com.cjc.app.model.StateMasterEntity;
import com.cjc.app.model.UserRegistration;
import com.cjc.app.repo.CityRepository;
import com.cjc.app.repo.CountryRepository;
import com.cjc.app.repo.StateRepository;
import com.cjc.app.repo.UserRegistrationRepo;

@Service
public class UserRegistrationServiceImpl implements UserRegistrationService {

	@Autowired
	private UserRegistrationRepo userrepo;

	@Autowired
	private EmailService emailservice;

	@Autowired
	private PasswordGenerate passwordgenerate;

	@Autowired
	private CountryRepository countryrepo;

	@Autowired
	private StateRepository staterepo;

	@Autowired
	private CityRepository cityrepo;

	@Override
	public UserRegistration saveUser(UserRegistration user) {

		boolean flag = userrepo.existsByemail(user.getEmail());
		if (flag) {
			UserAlreadyExistException e = new UserAlreadyExistException("User Already exists By given Email Id");
			throw e;
		}
		Date birthdate = user.getBirthdate();
		if (birthdate.getYear() < 1900 && birthdate.getYear() > 2025) {
			InvalidBirthdate e = new InvalidBirthdate("Invalid Birthdate..");
			throw e;
		}

		String temppassword = passwordgenerate.generateRandomPassword();
		user.setPassword(temppassword);
		user.setAccountstatus("Lock");
		UserRegistration savedUser = userrepo.save(user);

		String fullname = user.getFname() + user.getLname();
		emailservice.sendMail(user.getEmail(), fullname, temppassword);

		return savedUser;
	}

//	@Override
//	public UserRegistration unlockAccount(UserRegistration user) {
//		UserRegistration saveUser=userrepo.getByemail();
//		if(user.getPassword().equals(saveUser.getPassword())) {
//			
//		}
//		return null;
//	}

	@Override
	public Map<Integer, String> loadCountries() {

		List<CountryMasterEntity> countries = countryrepo.findAll();

		Map<Integer, String> countryMap = new HashMap<Integer, String>();

		for (CountryMasterEntity entity : countries) {

			countryMap.put(entity.getCountryid(), entity.getCountryname());
		}

		return countryMap;
	}

	@Override
	public Map<Integer, String> loadStates(Integer countryid) {
		List<StateMasterEntity> states = staterepo.findBycountryid(countryid);
		Map<Integer, String> stateMap = new HashMap<Integer, String>();

		for (StateMasterEntity entity : states) {
			stateMap.put(entity.getStateid(), entity.getStatename());
		}

		return stateMap;
	}

	@Override
	public Map<Integer, String> loadCities(Integer stateId) {
		List<CityMasterEntity> cities = cityrepo.findBystateid(stateId);

		Map<Integer, String> cityMap = new HashMap<Integer, String>();

		for (CityMasterEntity entity : cities) {
			cityMap.put(entity.getCityid(), entity.getCityname());
		}

		return cityMap;
	}

	@Override
	public UserRegistration unlockAccount(UserRegistration user) {
		boolean flag = userrepo.existsByemail(user.getEmail());
		UserRegistration saveduser = userrepo.getByemail(user.getEmail());

		if (flag) {
			String tempPassword = user.getPassword();
			if (tempPassword.equals(saveduser.getPassword())) {
				if (user.getNewpassword().equals(user.getConfirmNewPassword())) {
					saveduser.setPassword(user.getNewpassword());
					saveduser.setAccountstatus("Unlock");
					userrepo.save(saveduser);
				}
			}

		}
		return saveduser;
	}

	@Override
	public boolean signInUser(UserRegistration user) {
		boolean flag = userrepo.existsByemail(user.getEmail());
		UserRegistration savedUser = userrepo.getByemail(user.getEmail());
		String accountstatus = savedUser.getAccountstatus();
		if (flag) {
			if (user.getEmail().equals(savedUser.getEmail()) && user.getPassword().equals(savedUser.getPassword())
					&& accountstatus.equals("Unlock")) {
				userrepo.save(savedUser);
				return true;
			}
		}
		return false;
	}

	private String readEmailBodyContent(String fileName,UserRegistration savedUser) {
		String body="";
		
		StringBuffer sb=new StringBuffer();
		
		try {
			FileReader fr=new FileReader(fileName);
			
			BufferedReader br=new BufferedReader(fr);
			
			String str=br.readLine();
			
			while(str!=null) {
				sb.append(str);
				str=br.readLine();
			}
			body=sb.toString();
			
			body=body.replace("{fname}", savedUser.getFname());
			body=body.replace("{lname}", savedUser.getLname());
			body=body.replace("{password}", savedUser.getPassword());
		
			
			br.close();
			
			
		}
		catch (Exception e) {
			// TODO: handle exception
		}
		
		return body;
	}
	
	@Override
	public String forgotPassword(UserRegistration user) {
		boolean flag = userrepo.existsByemail(user.getEmail());
		if (flag) {
			UserRegistration savedUser = userrepo.getByemail(user.getEmail());
			String password = savedUser.getPassword();
			userrepo.save(savedUser);
			
			String fileName="Recover_Pass_Email_Body_Template.txt";
			
			String subject="Recover-Password-Complete";
			
			String body=readEmailBodyContent(fileName,savedUser);

			
			boolean isSent=emailservice.forgotPasswordMail(user.getEmail(), subject, body);
			if(!isSent) {
				return "ERROR";
			}

			
		}
		return "Password Sent to registered  Email ID";
	}
}
