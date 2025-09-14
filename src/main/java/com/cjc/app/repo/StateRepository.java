package com.cjc.app.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cjc.app.model.StateMasterEntity;
@Repository
public interface StateRepository  extends JpaRepository<StateMasterEntity, Integer>{

	List<StateMasterEntity> findBycountryid(Integer countryid);

}
