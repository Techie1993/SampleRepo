package com.jtc.Spring;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JTCAppConfig {
	@Bean(name = "myemails")
	public List<String> getEmails() {
		System.out.println("JTCAppConfig-getEmails()");
		List<String> ems = new ArrayList<String>();
		ems.add("akshay@gmail.com");
		ems.add("abc@gmail.com");
		ems.add("sam@gmail.com");
		ems.add("johndoe@gmail.com");
		return ems;

		}
	
	@Bean(name = "myphones")
	public Set<Integer> getPhones() {
		System.out.println("JTCAppConfig-getPhones()");
		Set<Integer> phs = new TreeSet<>();
		phs.add(9096);
		phs.add(8835);
		phs.add(88300);
		return phs;
	}
	
	@Bean(name = "myuser")
	public User createUser(List<String> myemails, Set<Integer> myphones) {
		System.out.println("JTCAppConfig-CreateUser()");
		User U1=new User(11,"abc@gmail.com",554,"male");
		U1.setEmails(myemails);
		U1.setPhones(myphones);
		return U1;	
		
	    }
	
	/*@Bean(name = "myuser")
	public User CollegeUser(List<String> myemails, Set<Integer> myphones) {
		System.out.println("JTCAppConfig-CreateUser()");
		User U2=new User(101,"Darran", 20,"male");
		U2.setEmails(myemails);
		U2.setPhones(myphones);
		return U2;	*/

    }
	
