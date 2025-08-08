package in.pentagon.studentApp.index;
import java.util.*;

import in.pentagon.studentApp.dao.StudentDAOImpl;
import in.pentagon.studentApp.dto.Student;

import java.sql.*;
public class Login {
  public static void login() {
	  Scanner sc=new Scanner(System.in);
	  StudentDAOImpl sdao=new StudentDAOImpl();
	  //Student s=new Student();
	  System.out.println("<---Login --->");
	  System.out.println("enter mail");
	  String n=sc.next();
	  System.out.println("enter password");
	  String pas=sc.next();
	  Student res= sdao.getStudent(n, pas);
	  int choice=0;
	  //res is object of Student class where all the student data was stored 
	  if(res!=null)
	  {
		  System.out.println("Login sccessfull!....Welcome "+res.getName());
		  do {
		       System.out.println("1. View Data");
		       System.out.println("2. Search Users");
		       System.out.println("3. Update account");
		       System.out.println("4. Reset Password");
		       System.out.println("5. Back to main menu");
		       if(res.getId()==1)
		       {
		    	   System.out.println("6. View ALl users Data");
		    	   System.out.println("7. delete the users");
		       }
		       choice=sc.nextInt();
		       switch(choice)
		       {
		       case 1:System.out.println(res);
		       break;
		       case 2://search user logic
		    	     System.out.println("enter the name of student");
		    	     String sname=sc.next();
		    	     ArrayList<Student> slist= sdao.getStudent(sname);
		    	     for(Student obj:slist)
		    	      {
		    	    	  System.out.println("Student ID: "+obj.getId());
		    	    	  System.out.println("Student name: "+obj.getName());
		    	    	  System.out.println("Student mail: "+obj.getMail());
		    	    	  System.out.println("Student Branch: "+obj.getBranch());
		    	    	  System.out.println("Student Location: "+obj.getLoc());
		    	    	  
		    	      }
		    	   break;
		       case 3:Update.update(res);//res is a completely filled object
		    	   break;
		       case 4:Password.reset(res);
		    	   break;
		       case 5:System.out.println("Going back to main menu.....");
		       break;
		       case 6://view all user data logic
		    	      System.out.println("Our users are :.............");
		    	      ArrayList<Student> studentList=sdao.getStudent();
		    	      for(Student obj:studentList)
		    	      {
		    	    	  System.out.println(obj);
		    	      }
		       break;
		       case 7://Delete users
		    	      Delete.delete();
		    	      break;
		       default: System.out.println("Invalid choice try again");
		        break;
		       }
		    }while(choice!=5);//condition for going back to main menu
		  
	  }
	  else {
		  System.out.println("Failed to login!!!!!!!!!!!!!!!!");
	  }
	  
  }
}
