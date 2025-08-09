package com.nt.service;

import java.util.List;

import com.nt.model.Hospital;

public interface IHospitalService {
	
	//public abstract method throwing exception
	
	public List<Hospital> fetchAllHospitalCity(String city1 , String city2)throws Exception;
	
	public String  fetchStatus(Hospital hosp)throws Exception;

}
