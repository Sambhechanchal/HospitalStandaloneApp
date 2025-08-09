package com.nt.dao;

import java.util.List;

import com.nt.model.Hospital;

public interface IHospitalDAO {
	
	// abstract methods
	public List<Hospital> getHospitalByCity(String city1 , String city2) throws Exception;
	
	public int insertHospital(Hospital hosp)throws Exception;

}