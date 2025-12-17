package com.kodnest.FourthSpring;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Department {
	int id;
	String name;
	String location;
	
	
	public Department(@Value("${dept.id}")int id,@Value("${dept.name}") String name,@Value("${dept.location}") String location) {
		super();
		this.id = id;
		this.name = name;
		this.location = location;
	}
	
	
}
