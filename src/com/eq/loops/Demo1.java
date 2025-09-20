package com.eq.loops;

public class Demo1 {
	
	public static void main(String[] args) {
		
		int[] numbers= {23,34,3445,566,4545,66};
		//1 to 10 
		
		//System.out.println(numbers.length);
		
		
		for(int i=0;i<numbers.length;i++)
		{
			System.out.println(numbers[i]);			
		}
		
		
		for(int x : numbers)
		{
			System.out.println(x);
		}
	}

}
