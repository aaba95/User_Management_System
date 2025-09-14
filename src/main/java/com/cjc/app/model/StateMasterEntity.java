package com.cjc.app.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "STATE_MASTER")
public class StateMasterEntity {

	@Id
	@Column(name = "STATE_ID")
	private Integer stateid;
	
	@Column(name = "STATE_NAME")
	private String statename;
	
	@Column(name = "COUNTRY_ID")
	private Integer countryid;

	public Integer getStateid() {
		return stateid;
	}

	public void setStateid(Integer stateid) {
		this.stateid = stateid;
	}

	public String getStatename() {
		return statename;
	}

	public void setStatename(String statename) {
		this.statename = statename;
	}

	public Integer getCountryid() {
		return countryid;
	}

	public void setCountryid(Integer countryid) {
		this.countryid = countryid;
	}
	
	
	
}
