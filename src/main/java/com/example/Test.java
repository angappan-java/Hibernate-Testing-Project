package com.example;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(
		name="HibernateTest",
		uniqueConstraints= {@UniqueConstraint(columnNames="Email"),
				@UniqueConstraint(columnNames="Phonenumber")}
		)
public class Test {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int tid;
    
    @Column
    private String Name;
    
    @Column(unique=true,nullable=false)
    private String Email;
    
    @Column(nullable=false)
    private int age;
    
    @Column(unique=true,length=10,nullable=false)
    private String Phonenumber;
    
    
	public int getTid() {
		return tid;
	}
	
	public String getName() {
		return Name;
	}
	public void setName(String name) {
		Name = name;
	}
	public String getEmail() {
		return Email;
	}
	public void setEmail(String email) {
		Email = email;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getPhonenumber() {
		return Phonenumber;
	}
	public void setPhonenumber(String phonenumber) {
		Phonenumber = phonenumber;
	}
    
	public String toString() {
		
		return "Id :"+tid+" "+"Name :"+Name+" "+"Email :"+Email+" "+"Age :"+age+" "+"Phonenumber :"+Phonenumber;
	}
	

	
}
