package com.eq.datatypes;

public class Demo3Array {

	
	public static void main(String[] args) {
		
		
		String[][] arr= { {"saul", "88889990"} , {"kim","kim123"}, {"peter","peter123"} };
		
		System.out.println(arr[0][0]);
		System.out.println(arr[0][1]);
		
		System.out.println(arr[1][0]);
		System.out.println(arr[1][1]);
		
		System.out.println(arr[2][0]);
		System.out.println(arr[2][1]);
		
		
		Object[][] arr1=new Object[3][2]; 
		//i --> number of testcase
		//j--> number of parameter
		arr1[0][0]="saul";
		arr1[0][1]="saul123";
		
		arr1[1][0]="kim";
		arr1[1][1]="kim123";
		
		arr1[2][0]="peter";
		arr1[2][1]="peter123";
		
		
		
		
	}
}
