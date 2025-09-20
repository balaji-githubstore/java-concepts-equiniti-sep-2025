package com.eq.inheritancedemo;

abstract class Father {
	public int fAge = 60;
	
	public Father(int f)
	{
		System.out.println("father constructor");
	}
	public void onlyFatherSytle() {
		System.out.println("father style!!!");
	}
	public void fatherSytle() {
		System.out.println("father style!!!");
	}
	
	public abstract void sonStyle();
}

class Son extends Father
{
	public int sAge=20;
	
	public Son(int f,int s)
	{
		super(f);
		System.out.println("Son constructor");
	}
	
	public void sonStyle()
	{
		System.out.println("son style");
	}
	
	public void fatherSytle() {
		System.out.println("father style+some unique!!!");
	}
}

public class Demo1Test {

	public static void main(String[] args) {
//		
//		Father s=new Son(58,18);
//		
//		System.out.println(s.fAge);
//		//System.out.println(s.sAge);
//		
//		//s.fatherSytle();
//		//s.sonStyle();
//		
//		s.fatherSytle();
//		s.onlyFatherSytle();
		
	   Father f=	new Son(58, 20);
	   f.onlyFatherSytle();
	   f.fatherSytle();
	   
	   Son s=(Son) f;
	   s.sonStyle();

	}

}
