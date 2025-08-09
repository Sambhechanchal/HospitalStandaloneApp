package com.nt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.nt.model.Hospital;
import com.nt.service.IHospitalService;

@Controller("controller")
public class PayrollOperationController{

	@Autowired
	private IHospitalService empService;
	
	
	public List<Hospital> showHospitalByCity(String city1, String city2) throws Exception {
		System.out.println("PayrollOperationController.showEmployeeByDesg()");
		List<Hospital> list = empService.fetchAllHospitalCity(city1,city2);
		return list;
	}
	
	public String showInsertStatus(Hospital hosp)throws Exception{
		
		String msg = empService.fetchStatus(hosp);
		
		return msg;
	}

}
