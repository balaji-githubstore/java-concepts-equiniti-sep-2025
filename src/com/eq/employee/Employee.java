package com.eq.employee;

public class Employee {
	
	public int empId;
	public String empName;
	public double empSalary;
	public static String companyName;
	
	public Employee(int empId)
	{
		this.empId=empId;
		System.out.println("chrome launch");
	}
	public Employee(double empId)
	{

	}
	
	public Employee(int empId,String empName)
	{
		this.empId=empId;
		this.empName=empName;
	}
	
	public Employee(String empName,int empId)
	{
		this(empId,empName);
	}
	
	
	public void displayEmployeeRecord()
	{
		System.out.println("Employee Id:"+empId);
		System.out.println("Employee Name:"+empName);
		System.out.println(empSalary);
		System.out.println(Employee.companyName);
		System.out.println("--------------------------");
	}

	//pass by reference
	public static void displayEmployeeRecord1(Employee x)
	{
		System.out.println(x.empId);
		System.out.println(x.empName);
		System.out.println(x.empSalary);
		System.out.println(Employee.companyName);
		System.out.println("--------------------------");
	}
	
//    public static Employee createEmployeeInstance()
//    {
//    		Employee e=new Employee();
//    		return e;
//    }
	
}
