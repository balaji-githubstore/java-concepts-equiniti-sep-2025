package com.eq.datatypes;

public class Demo1Datatypes {

	public static void main(String[] args) {
		
		byte a=100; //8 bits //a will be reserved for byte 
		short b=100; //16 bits 
		int c=100; //32 bits 
		
		long d=100L;  //64 bits 
		
		//1000 students --> byte --> 8000 bits of memory 
		//--> int --> 32 bits --> 32000 bits of memory 
		
		float e=10.2f; //32bits 
		double f=10.2; //64 bits 
		
		char letter='b'; //16 bits 
		boolean check=true;
		
		
		String myName="bala"; //4*16 bits 
		
		System.out.println(myName);
		
		System.out.println(myName.charAt(3));
		
		System.out.println(myName.toUpperCase());
		
		
		int z=(int) 10.3;
		
		System.out.println(z);
		
		System.out.println((double)4/3);
		
	}
	
}
