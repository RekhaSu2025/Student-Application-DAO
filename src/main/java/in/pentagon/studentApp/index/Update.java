package in.pentagon.studentApp.index;

import java.util.Scanner;

import in.pentagon.studentApp.dao.StudentDAOImpl;
import in.pentagon.studentApp.dao.studentDAO;
import in.pentagon.studentApp.dto.Student;

public class Update {
	public static void update(Student s)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("<----Update the account--->");
		int choice=0;
		studentDAO sdao=new StudentDAOImpl();
		do {
			System.out.println("1. Name");
			System.out.println("2. Phone");
			System.out.println("3. Mail");
			System.out.println("4. Branch");
			System.out.println("5. Location");
			System.out.println("6. Go back to dashboard");
			choice=sc.nextInt();
			switch(choice)
			{
			case 1:System.out.println("enter name to be update");
			       s.setName(sc.next());
			       break;
			case 2:System.out.println("enter Phone number to be update");
		           s.setPhone(sc.nextLong());
		            break;
			case 3:System.out.println("enter Mail to be update");
		       s.setMail(sc.next());
		       break;
			case 4:System.out.println("enter Branch to be update");
		       s.setBranch(sc.next());
		       break;
			case 5:System.out.println("enter Location to be update");
		       s.setLoc(sc.next());
		       break;
			case 6:System.out.println("Go back to dashboard");
		       break;
		       default:System.out.println("Invalid choice,Please enter valid choice");
			}
			boolean res=sdao.updateStudent(s);
			if(res)
			{
				System.out.println("Updated SUccessfully.......");			
			}
			else
			{
				System.out.println("Failed to update!!!!!!!!!...");
			}
			
		}while(choice!=6);
	}

}
