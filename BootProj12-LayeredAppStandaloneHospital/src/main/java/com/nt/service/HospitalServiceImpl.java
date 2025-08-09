package com.nt.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nt.dao.IHospitalDAO;
import com.nt.model.Hospital;

@Service("service")
public class HospitalServiceImpl implements IHospitalService {

	
	// dao interface reference variable
	@Autowired
	private IHospitalDAO dao ;
	@Override
	public List<Hospital> fetchAllHospitalCity(String city1, String city2) throws Exception {
		System.out.println("HospitalServiceImpl.fetchAllHospitalCity()");
		city1 = city1.toUpperCase();
		city2 = city2.toUpperCase();
		
		List<Hospital> list = dao.getHospitalByCity(city1, city2);
				
		
		return list;
	}

	// fetch emp details  to insert 
	@Override
	public String fetchStatus(Hospital hosp) throws Exception {
		System.out.println("IHospitalServiceImpl.fetchStatus()");
		int count = dao.insertHospital(hosp);
		
		return (count==0)?"Insertion Failed" :"Inserted Successfully" ;
	}
}
