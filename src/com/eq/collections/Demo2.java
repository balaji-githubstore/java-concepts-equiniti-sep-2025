package com.eq.collections;

import java.util.ArrayList;

import com.eq.employee.Employee;

//non-generic type - not recommended
public class Demo2 {
	
	public static void main(String[] args) {
	
		ArrayList lists=new ArrayList();
		
		lists.add(10); //boxing
		lists.add(10.2);
		lists.add("king");
//		lists.add(new Employee());
		
		
		
		System.out.println();
		
		
		int a=(int) lists.get(0); //unboxing
		System.out.println(a);
		
	}

}
