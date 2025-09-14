package com.cjc.app.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

import com.cjc.app.model.UserRegistration;

@Repository
@EnableJpaRepositories
public interface UserRegistrationRepo extends JpaRepository<UserRegistration, Integer>{

	boolean existsByemail(String email);

	UserRegistration getByemail(String email);

	

	

	//UserRegistration getByemail();



}
