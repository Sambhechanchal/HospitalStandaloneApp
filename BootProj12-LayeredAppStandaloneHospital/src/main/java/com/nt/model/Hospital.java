package com.nt.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Data

public class Hospital {

	// property
	private String hName;
	private String city ;
	private String specialization;
	private  double fees;
	
	

}
