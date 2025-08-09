package com.nt.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.nt.model.Hospital;

@Repository("dao")
public class HospitalDAOImpl implements IHospitalDAO {

	//DataSource object
	@Autowired
	private DataSource ds;
	
	// PREPARED STATEMENT (ALWASY PRIVATE CONSTANT)
	private static final String GET_EMP_BY_DESG ="SELECT HNAME , HCITY , HSPECIALIZATION , HFEES FROM HOSPITAL WHERE HCITY IN(?,?) ORDER BY HCITY";
	private static final String INSERT_EMP_DATA = "INSERT INTO Hospital(HNAME , HCITY , HSPECIALIZATION , HFEES) VALUES(?,?,?,?)";
	
	@Override
	public List<Hospital> getHospitalByCity(String city1, String city2) throws Exception {
			System.out.println("HospitalDAOImpl.getHospitalByCity()");
			List<Hospital> list = new ArrayList<Hospital>();
			try(
					
					// get connection object
					Connection con = ds.getConnection();
					
					// get prepared stmt object
					PreparedStatement ps = con.prepareStatement(GET_EMP_BY_DESG);
					){
				
				ps.setString(1, city1);
				ps.setString(2, city2);
				
				try(ResultSet rs = ps.executeQuery()){
					
					while(rs.next()) {
						Hospital hosp = new Hospital();
						hosp.setHName(rs.getString(1));
						hosp.setCity(rs.getString(2));
						hosp.setSpecialization(rs.getString(3));
						hosp.setFees(rs.getDouble(4));
						list.add(hosp);
					}
				}
				
			}catch(Exception e) {
				throw e;
			}
		return list;
	}
	
	
	// insert details methods
	@Override
	public int insertHospital(Hospital hosp) throws Exception {
		System.out.println("HospitalDAOImpl.insertHospital()");
		int count =0;
		try(
				// get conection object from the datasource
				 Connection con = ds.getConnection();
				
				PreparedStatement ps = con.prepareStatement(INSERT_EMP_DATA);
				){
			// set value into prepared statement
			ps.setString(1,hosp.getHName());
			ps.setString(2,hosp.getCity());
			ps.setString(3,hosp.getSpecialization());
			ps.setDouble(4, hosp.getFees());
			
			count = ps.executeUpdate();
			
		}catch(Exception e){
			throw e;
		}
		return count;
	}

}
