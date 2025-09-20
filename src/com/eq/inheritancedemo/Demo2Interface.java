package com.eq.inheritancedemo;

interface WebDriverDemo1
{
	public abstract void get(String url);
	public abstract void quit();
}

interface JavascriptExector1
{
	void executeScript();
}

class ChromeDriver1 implements WebDriverDemo1,JavascriptExector1
{

	@Override
	public void get(String url) {
		// TODO Auto-generated method stub
		System.out.println("chrome url");
	}

	@Override
	public void quit() {
		// TODO Auto-generated method stub
		System.out.println("chrome quit");
	}

	@Override
	public void executeScript() {
		// TODO Auto-generated method stub
		
	}
	
}

class EdgeDriver1 implements WebDriverDemo1,JavascriptExector1
{

	@Override
	public void get(String url) {
		// TODO Auto-generated method stub
		System.out.println("edge url");
	}

	@Override
	public void quit() {
		// TODO Auto-generated method stub
		System.out.println("edge quit");
	}

	@Override
	public void executeScript() {
		// TODO Auto-generated method stub
		
	}
	
}


public class Demo2Interface {
	public static void main(String[] args) {
		
		WebDriverDemo1 driver=new EdgeDriver1();
		driver.get("google.com");
		driver.quit();
		
		JavascriptExector1 js=(JavascriptExector1) driver; //new EdgeDriver1()
		js.executeScript();
		
		//Demo2Interface d=(Demo2Interface) driver; //new EdgeDriver1()
		
	}

}
