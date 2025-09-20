package com.eq.employee;

public class EmployeeRunner {

	public static void main(String[] args) {
		
		Employee.companyName="EQ";
		
		Employee emp1=new Employee(101);
		Employee emp2=new Employee(102,"John");
		Employee emp3=new Employee("Peter",103);
//		Employee emp4= Employee.createEmployeeInstance();
		
		
		//load the employee details to emp1 (101,Saul,9000,EQ)
		emp1.empId=101;
		emp1.empName="Saul";
		emp1.empSalary=9000;
		
		emp2.empId=102;
		emp2.empName="Peter";
		emp2.empSalary=4000;

		System.out.println(emp1);
		System.out.println(emp2);
		System.out.println(emp3);
		
		emp2.displayEmployeeRecord();
		emp3.displayEmployeeRecord();
		
		Employee.displayEmployeeRecord1(emp2);
		
//		Employee[] arr=new Employee[3];
//		arr[0]=emp1;
//		arr[1]=emp2;
//		arr[2]=emp3;
//		
//		System.out.println(emp1.empId);
//		System.out.println(arr[0].empId);
		
		
//		Employee.createEmployeeInstance().displayEmployeeRecord();
		
	}

}
