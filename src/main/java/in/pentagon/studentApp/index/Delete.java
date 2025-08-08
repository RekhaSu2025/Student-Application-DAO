package in.pentagon.studentApp.index;

import java.util.Scanner;
import in.pentagon.studentApp.dao.StudentDAOImpl;
import in.pentagon.studentApp.dao.studentDAO;


public interface Delete {
  public static void delete()
  {
	  Scanner sc=new Scanner(System.in);
	  studentDAO sdao=new StudentDAOImpl();
	  System.out.println("Enter  id to be delete :");
	  int sid=sc.nextInt();
	  boolean result=sdao.deleteStudent(sid);
	  if(result)
	  {
		  System.out.println("student with id "+sid+"deleted successfully" );
	  }
	  else
	  {
		  System.out.println("Failed to delete");
	  }
	  
  }
}
