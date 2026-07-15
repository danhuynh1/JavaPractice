package com.mthree.data;

public class Employee {
	protected String firstName;
	protected String lastName;

	public Employee() {

	}

	public Employee(String firstName, String lastName) {
		this.firstName = firstName;
		this.lastName = lastName;
	}

	public void doWork() {
		// code to do work ...
	}

	public void createYearlyObjectives() {
		// code to create yearly objectives...
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
}