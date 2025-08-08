package in.pentagon.studentApp.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import in.pentagon.studentApp.dao.StudentDAOImpl;
import in.pentagon.studentApp.dto.Student;
import jakarta.servlet.ServletException;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@WebServlet("/login")
public class login extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		StudentDAOImpl sdao=new StudentDAOImpl();
		//PrintWriter out=resp.getWriter();
		
		//create session obj
		HttpSession ss=req.getSession(true);
		//collecting the data from the UI
		//string name =req.getParameter("name");
		//s.setName(name);
		String mail=(req.getParameter("mail"));
		String pass=(req.getParameter("password"));
		Student res= sdao.getStudent(mail, pass);
		if(res!=null)
		  {
			
			 //out.println("<h1>Login successfull!....Welcome "+res.getName()+"</h1>");
			req.setAttribute("success","<h1>Login successfull!....Welcome "+res.getName()+"</h1>" );
			ss.setAttribute("Student",res);
			
			RequestDispatcher rd=req.getRequestDispatcher("Dashboard.jsp");
			rd.forward(req, resp);
		  }
		else
		{
			//out.println("<h1>Failed to login</h1>");
			req.setAttribute("error","Login failed!...." );
			RequestDispatcher rd=req.getRequestDispatcher("login.jsp");
			rd.forward(req, resp);
		}

   }
}

