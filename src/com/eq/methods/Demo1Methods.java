package com.eq.methods;

import com.eq.formulae.Area;

public class Demo1Methods {

	public static void main(String[] args) {

		
		Area obj=new Area();
		// int radius=10;

		double result = obj.areaOfCircle(10);
		System.out.println(result);

		result = obj.areaOfCircle(20);
		System.out.println(result);

		System.out.println(obj.areaOfCircle(30));

		double result1 = Area.areaOfRectangle(10, 10.2);
		System.out.println(result1);

		System.out.println(Area.areaOfTriangle(25, 1));
		
		String myName= Area.getAuthorName();
		System.out.println(myName);
		
		obj.quit();
	}
}
