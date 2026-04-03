package com.jtc.Spring;

public class College {
		private int cid;
		private String cname;
		private String stream;
		private int age;
		
		public College() {
			System.out.println("Default Constructor in College...");
		}

		public College(int cid, String cname, String stream, int age) {
			super();
			this.cid = cid;
			this.cname = cname;
			this.stream = stream;
			this.age = age;
		}

		@Override
		public String toString() {
			return "College [cid=" + cid + ", cname=" + cname + ", stream=" + stream + ", age=" + age + "]";
		}
    }
