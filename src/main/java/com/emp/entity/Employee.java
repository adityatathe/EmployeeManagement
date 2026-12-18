package com.emp.entity;

public class Employee {

		private int id;
		private String name;
		private String number;
		private String email;
		private String department;
		private String designation;
		private String address;
		private float sal;
		public int getId() {
			return id;
		}
		public void setId(int id) {
			this.id = id;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public String getNumber() {
			return number;
		}
		public void setNumber(String number) {
			this.number = number;
		}
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
		public String getDepartment() {
			return department;
		}
		public void setDepartment(String department) {
			this.department = department;
		}
		public String getDesignation() {
			return designation;
		}
		public void setDesignation(String designation) {
			this.designation = designation;
		}
		public String getAddress() {
			return address;
		}
		public void setAddress(String address) {
			this.address = address;
		}
		public float getSal() {
			return sal;
		}
		public void setSal(float sal) {
			this.sal = sal;
		}
		@Override
		public String toString() {
			return "Employee [id=" + id + ", name=" + name + ", number=" + number + ", email=" + email + ", department="
					+ department + ", designation=" + designation + ", address=" + address + ", sal=" + sal + "]";
		}
		public Employee(int id, String name, String number, String email, String department, String designation,
				String address, float sal) {
			super();
			this.id = id;
			this.name = name;
			this.number = number;
			this.email = email;
			this.department = department;
			this.designation = designation;
			this.address = address;
			this.sal = sal;
		}
		
		public Employee() {
			
		}
		
		
}
