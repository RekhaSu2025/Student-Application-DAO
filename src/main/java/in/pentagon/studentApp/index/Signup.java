package in.pentagon.studentApp.index;
import java.util.*;

import in.pentagon.studentApp.dao.StudentDAOImpl;
import in.pentagon.studentApp.dto.Student;

public class Signup {
   public static void signup()
   {
	   Scanner sc=new Scanner(System.in);
	   //Engine e= new Petrol();
	   //payment p=new Credit();
	   StudentDAOImpl sdao=new StudentDAOImpl();
	   //creation of POJO class object
	   Student s=new Student();
	   System.out.println("<-- Student Signup-->");
	   System.out.println("ENter name :");
	   //String name=sc.next();
	   //s.setName(name);
	   s.setName(sc.next());
	   System.out.println("ENter phone:");
	   s.setPhone(sc.nextLong());
	   System.out.println("ENter mail id:");
	   s.setMail(sc.next());
	   System.out.println("ENter branch:");
	   s.setBranch(sc.next());
	   System.out.println("ENter LOCATION:");
	   s.setLoc(sc.next());
	   System.out.println("ENter password:");
	   String pass=sc.next();
	   System.out.println("ENter confirm password:");
	   String confirmpass=sc.next();
	   //validate the password
	   if(pass.equals(confirmpass)) {
		   s.setPassword(pass);
		   boolean res=sdao.insertStudent(s);
		   if(res==true)
		   {
			   System.out.println("Data Inserted successfully");
		   }
		   else
		   {
			   System.out.println("Failed to add data......!!!!");
		   }
	   }
	   else
	   {
		   System.out.println("Password mismatched!!!!!!!!!!");
	   }
   }
}
