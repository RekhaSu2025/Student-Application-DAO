package in.pentagon.studentApp.index;

import java.util.Scanner;

import in.pentagon.studentApp.dao.StudentDAOImpl;
import in.pentagon.studentApp.dao.studentDAO;
import in.pentagon.studentApp.dto.Student;

public class Password {
   public static void forgot() {
	   
	   Scanner sc=new Scanner(System.in);
	   StudentDAOImpl sdao=new StudentDAOImpl();
	   Student s=new Student();
	   System.out.println("<---Forgot Password--->");
	   //public Student getStudent(long phone,String name);
	   System.out.println("enter your phone number");
	   long ph=sc.nextLong();
	   System.out.println("ENter your mail");
	   String mail=sc.next();
	   Student res= sdao.getStudent(ph,mail);
	   if(res!=null)
		  {
		   System.out.println("Set the new password");
			String pass=sc.next();
			System.out.println("enter confirm password");
			String cpass=sc.next();
			if(pass.equals(cpass))
			{
				res.setPassword(pass);
				boolean result=sdao.updateStudent(res);
				if(result)
				{
					System.out.println("password updated successfully");
				}
				else
				{
					System.out.println("Failed to update password.....");
				}
			}
			else
			{
				System.out.println("Mismatched password");
			}
		  }
		  else {
			  System.out.println("Phone number and mail are not matched!......");
		  }
   }
	
   public static void reset(Student res)
   {
	  
	   Scanner sc=new Scanner(System.in);
		studentDAO sdao=new StudentDAOImpl();
		System.out.println("enter phone number:");
		long ph=sc.nextLong();
		System.out.println("enter mail iD:");
		String mail=sc.next();
		if(res.getPhone()==ph && res.getMail().equals(mail))
		{
			System.out.println("Set the new password");
			String pass=sc.next();
			System.out.println("enter confirm password");
			String cpass=sc.next();
			if(pass.equals(cpass))
			{
				res.setPassword(pass);
				boolean result=sdao.updateStudent(res);
				if(result)
				{
					System.out.println("password updated successfully");
				}
				else
				{
					System.out.println("Failed to update password.....");
				}
			}
			else
			{
				System.out.println("Mismatched password");
			}
		}
		else
		{
			System.out.println("Incorrect phone and mail");
		}
	
   } 
}


