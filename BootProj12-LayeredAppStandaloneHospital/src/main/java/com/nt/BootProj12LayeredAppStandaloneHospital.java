package com.nt;

import java.util.List;
import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.nt.controller.PayrollOperationController;

import com.nt.model.Hospital;

@SpringBootApplication
public class BootProj12LayeredAppStandaloneHospital{

    private final PayrollOperationController controller;


    BootProj12LayeredAppStandaloneHospital(PayrollOperationController controller) {
        this.controller = controller;
    }
	

	public static void main(String[] args) {
		try(
				ConfigurableApplicationContext ctx =SpringApplication.run(BootProj12LayeredAppStandaloneHospital.class, args);
				Scanner sc = new Scanner(System.in);
				){
			
			// getting the controller class object ref
			PayrollOperationController control = ctx.getBean("controller", PayrollOperationController.class);
			
			
			// taking input details from the end user
			
			System.out.print("Enter hospital name :");
			String hname = sc.next();
			System.out.println("Enter city : ");
			String city = sc.next();
			System.out.println("Enter specialization : ");
			String specialization = sc.next();
			System.out.println("Enter check up fees");
			double fees = sc.nextDouble();
			
			Hospital hosp = new Hospital();
			 hosp.setHName(hname);
			 hosp.setCity(city);
			 hosp.setSpecialization(specialization);
			 hosp.setFees(fees);
			
			try{
				String msg = control.showInsertStatus(hosp);
				System.out.println(" Data inserted successfully!!! ");
			}catch(Exception e ) {
				System.out.println("Invalid Details: " + e.getMessage());
			}
			
			
			System.out.print("Enter City 1:");
			String city1 = sc.next();
			System.out.print("\nEnter City 2:");
			String city2 = sc.next();
			

			List<Hospital> list = control.showHospitalByCity(city1,city2);
			list.forEach(hp ->{System.out.println(hp);});
		}catch(Exception e) {
			System.out.println("Invalid Details SQLException" + e.getMessage());
		}
	}

}
