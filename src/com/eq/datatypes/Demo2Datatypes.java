package com.eq.datatypes;

public class Demo2Datatypes {
	
	public static void main(String[] args) {
		
		//10, 20, 30, 40, 50 
		
		int[] myNumber=new int[5]; //5*32 bits 
		
		myNumber[0]=10;
		myNumber[1]=20;
		myNumber[2]=30;
		
		System.out.println(myNumber);
		
		System.out.println(myNumber[0]);
		System.out.println(myNumber[1]);
		System.out.println(myNumber[3]);
		
		myNumber=new int[6];
		
		double[] arr1=new double[2]; //2*64 bits 
		System.out.println(arr1[0]);
		System.out.println(arr1[1]);
		
		char[] arr2=new char[2];
		arr2[0]='$';
		System.out.println(arr2[0]);
		System.out.println(arr2[1]);
		
		//red,yellow,green
		String[] colors=new String[3]; //
		colors[0]="red";
//		colors[1]="yellow";
		colors[2]="green";
		
		
		System.out.println(colors);
		System.out.println(colors[0]);
		System.out.println(colors[1]);
		System.out.println(colors[2]);
		
		
		String[] arr3= {"red","blue","orange"};
		System.out.println(arr3[1]);
		
		System.out.println(arr3.length);
		
		
	}

}
