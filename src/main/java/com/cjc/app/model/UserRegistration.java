package com.cjc.app.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.Email;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import org.springframework.lang.NonNull;

import com.fasterxml.jackson.annotation.JsonFormat;

@Entity
public class UserRegistration {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	@NotNull // JPA Validation in SB
	@Size(min = 2, max = 25)
	private String fname;

	private String lname;
	@NotNull
	@Email
	@Column(unique = true)
	private String email;
	@NotNull
	@Column(unique = true)
	private long mobileno;

	@JsonFormat(pattern = "yyyy-MM-dd") // Format for JSON input/output
	@Temporal(TemporalType.DATE) // Only store date without time
	private Date birthdate;

	private String gender;

	private String country;

	private String state;

	private String city;

	private String accountstatus;

	private String password;

	private String newpassword;

	private String confirmNewPassword;

	private Integer countryid;

	private Integer stateid;

	private Integer cityid;

	public UserRegistration() {
		// TODO Auto-generated constructor stub
	}

	public UserRegistration(int id, @NotNull @Size(min = 2, max = 25) String fname, String lname,
			@NotNull @Email String email, @NotNull long mobileno, Date birthdate, String gender, String country,
			String state, String city, String accountstatus, String password, Integer countryid, Integer stateid,
			Integer cityid) {
		super();
		this.id = id;
		this.fname = fname;
		this.lname = lname;
		this.email = email;
		this.mobileno = mobileno;
		this.birthdate = birthdate;
		this.gender = gender;
		this.country = country;
		this.state = state;
		this.city = city;
		this.accountstatus = accountstatus;
		this.password = password;
		this.countryid = countryid;
		this.stateid = stateid;
		this.cityid = cityid;
	}
	
	

	public String getNewpassword() {
		return newpassword;
	}

	public void setNewpassword(String newpassword) {
		this.newpassword = newpassword;
	}

	public String getConfirmNewPassword() {
		return confirmNewPassword;
	}

	public void setConfirmNewPassword(String confirmNewPassword) {
		this.confirmNewPassword = confirmNewPassword;
	}

	public Integer getCountryid() {
		return countryid;
	}

	public void setCountryid(Integer countryid) {
		this.countryid = countryid;
	}

	public Integer getStateid() {
		return stateid;
	}

	public void setStateid(Integer stateid) {
		this.stateid = stateid;
	}

	public Integer getCityid() {
		return cityid;
	}

	public void setCityid(Integer cityid) {
		this.cityid = cityid;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getAccountstatus() {
		return accountstatus;
	}

	public void setAccountstatus(String accountstatus) {
		this.accountstatus = accountstatus;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getFname() {
		return fname;
	}

	public void setFname(String fname) {
		this.fname = fname;
	}

	public String getLname() {
		return lname;
	}

	public void setLname(String lname) {
		this.lname = lname;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public long getMobileno() {
		return mobileno;
	}

	public void setMobileno(long mobileno) {
		this.mobileno = mobileno;
	}

	public Date getBirthdate() {
		return birthdate;
	}

	public void setBirthdate(Date birthdate) {
		this.birthdate = birthdate;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	@Override
	public String toString() {
		return "UserRegistration [id=" + id + ", fname=" + fname + ", lname=" + lname + ", email=" + email
				+ ", mobileno=" + mobileno + ", birthdate=" + birthdate + ", gender=" + gender + ", country=" + country
				+ ", state=" + state + ", city=" + city + ", accountstatus=" + accountstatus + ",password=" + password
				+ "]";
	}

}
