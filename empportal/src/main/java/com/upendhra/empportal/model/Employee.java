package com.upendhra.empportal.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="employee79")
@Setter
@Getter
public class Employee {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	Integer eid;
	String ename;
	Integer salary;
	Integer age;
	String city; 
	String state;
	
	public Integer getEid() {
	    return eid;
	}

	public String getEname() {
	    return ename;
	}
	public void setEname(String ename) {
		this.ename = ename;
	}
	
	public Integer getAge() {
		return age;
	}
	
	public void setAge(Integer age) {
        this.age = age;
    }

	public String getCity() {
		return city;
	}
	
	public void setCity(String city) {
        this.city = city;
    }

	public Integer getSalary() {
		return salary;
	}
	
	public void setSalary(Integer salary) {
        this.salary = salary;
    }


	public String getState() {
		return state;
	}
	
	public void setState(String state) {
        this.state = state;
    }

	
}
