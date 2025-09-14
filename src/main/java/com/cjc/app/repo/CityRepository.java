package com.cjc.app.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cjc.app.model.CityMasterEntity;

@Repository
public interface CityRepository  extends JpaRepository<CityMasterEntity, Integer>{

	List<CityMasterEntity> findBystateid(Integer stateId);

}
