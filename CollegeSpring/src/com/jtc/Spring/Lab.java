package com.jtc.Spring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Lab {

	public static void main(String[] args) {
		ApplicationContext ctx=new AnnotationConfigApplicationContext(JTCAppConfig.class);
		User U1=(User) ctx.getBean("myuser");
		System.out.println(U1.getEmails());
		System.out.println(U1.getPhones());
		
		System.out.println("Getting emails\n");
		for(String email:U1.getEmails()) {
			System.out.println(email);
		}
		System.out.println("Getting Phone Number\n");
		for(long phone:U1.getPhones()) {
			System.out.println(phone);
		}

	}

}
