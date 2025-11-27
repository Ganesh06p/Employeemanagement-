package EmployeeDriver;

import java.util.List;
import java.util.Scanner;

import EmployeeService.EmployeeService;

public class EmployeeDriver{
	public static void main(String[] args) {
		System.out.println("WELCOME TO EMPLOYE MANAGEMENT APPLICATION");

		System.out.println("MENU DETAILS:");

		System.out.println("Press 1 to register employee");
        System.out.println("press 2 to update employe");
        System.out.println("press 3 to delete employe");
        System.out.println("press 4 to fetch all employe data");
       Scanner sc= new Scanner(System.in);
        System.out.println("enter your choice");
        int choice=sc.nextInt();
       EmployeeService e1=new EmployeeService();
        
        switch (choice) {
		case 1:
			int res=e1.save();
			if (res!=0) {
				System.out.println("data saved!!!");
			}
			else
			{
				System.out.println("data not saved");
			}
			break;
		case 2:
			int res1=e1.update();
			if(res1!=0) {
				System.out.println("date is update sucessfully");
			}
			else {
				System.out.println("data will not update");
			}
			break;
		case 3:
			int res2=e1.delete();
			if(res2!=0) {
				System.out.println("date is delete sucessfully");
			}
			else {
				System.out.println("data will not delete");
			}
			break;
		
		case 4:
			List<Employee>emp=e1.getAll();
			if(emp!=null) {
				for(Employee empp:emp) {
					System.out.println(empp.id+" "+empp.name+" "+empp.age+" "+empp.salary);
				System.out.println("-------");
				}
			}
			else {
				System.out.println("no dada is present");
			}break;
			 }
        
	}
}



