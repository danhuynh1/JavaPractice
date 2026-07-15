package com.mthree.helloworld;

import java.util.HashMap;
import java.util.Map;

import com.mthree.data.Employee;
import com.mthree.data.Manager;

public class Hello {
	public static void main(String args[]) {
		Manager manager = new Manager();
		Manager manager2 = new Manager();
		manager.setFirstName("bob");

		Employee employee = new Employee();
		employee.setFirstName("bill");

		Employee employee2 = new Employee("bryan", "ff");

		manager2 = new Manager(employee);
		manager = new Manager(employee2);

		System.out.println("");
		employee = null;
		employee2 = null;
		
		
		Map<String,Manager> = new HashMap<>();
//		Dog dog1 = new Dog("peanut", 15);
//
//		Tail x = new Tail();
//		x.setTailType("Long");
//
//		dog1.setDogTail(x);
//
//		System.out.println(dog1.getDogTail());
//
//		Tail Tail2 = dog1.getDogTail();
//		
//		if (dog1.overweight()) {
//			System.out.println("hes fat !");
//		}
//
//		if (!dog1.overweight()) {
//			System.out.println("GOOD ");
//		}
//
//		int kk = 69;
//
//		String p = Integer.toString(kk);
//	}
	}
}
