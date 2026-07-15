package com.mthree.data;

public class Manager extends Employee {

	public Manager() {
		super("NO_FIRST_NAME", "NO_LAST_NAME");
	}

	public Manager(Employee e) {
		super(e.getFirstName(), e.getLastName());

	}

	public void hire() {
		// code to hire someone...
	}

	public void fire() {
		// code to fire someone...
	}

	public void givePerformanceReview() {
		// code to give performance review
	}
}