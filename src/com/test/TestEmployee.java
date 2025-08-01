package com.test;

public class TestEmployee {

	public static void main(String[] args) {

		Employee em = new Employee("madhura", 32, 30000);
		System.out.println(em.getName());
		System.out.println(em.getAge());
		System.out.println(em.getSalary());
		em.setName("mady");
		System.out.println(em.displayEmployeeDetail());

	}

}
