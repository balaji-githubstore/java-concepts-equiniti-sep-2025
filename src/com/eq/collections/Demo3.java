package com.eq.collections;

import java.util.ArrayList;
import java.util.List;

import com.eq.employee.Employee;

//generic type 
public class Demo3 {
	
	public static void main(String[] args) {
	
		List<String> lists=new ArrayList<String>();
		
		lists.add("red");
		lists.add("black");
		lists.add("blue");
		lists.add("green");
		lists.add("green");
		
		System.out.println(lists);
		System.out.println(lists.size());
		
		System.out.println(lists.get(2));
		
		lists.remove("green");
		
		System.out.println(lists);
		System.out.println(lists.size());
		
		
		for(String item  : lists)
		{
			System.out.println(item);
		}
	}

}
