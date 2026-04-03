package com.jtc.Spring;

import java.util.List;
import java.util.Set;

public class User {
		private int uid;
		private String uname;
		private int age;
		private String gender;
		private List<String>emails;
		private Set<Integer>phones;
		
		public User() {
			System.out.println("Default Constructor in class User...");
		}

		public User(int uid, String uname, int age, String gender) {
			super();
			this.uid = uid;
			this.uname = uname;
			this.age = age;
			this.gender = gender;
		}

		public List<String> getEmails() {
			return emails;
		}

		public void setEmails(List<String> emails) {
			this.emails = emails;
		}

		public Set<Integer> getPhones() {
			return phones;
		}

		public void setPhones(Set<Integer> phones) {
			this.phones = phones;
		}
  }
