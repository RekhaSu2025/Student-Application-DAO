package in.pentagon.studentApp.servlets;


import java.io.IOException;
import java.io.PrintWriter;

import in.pentagon.studentApp.dao.StudentDAOImpl;
import in.pentagon.studentApp.dto.Student;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/signup")
public class signup extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		//creating the object of POJO class 
		Student s=new Student();
		//creating ref obj of StudentDAO
		StudentDAOImpl sdao=new StudentDAOImpl();
		//PrintWriter out=resp.getWriter();
		//collecting the data from the UI
		//string name =req.getParameter("name");
		//s.setName(name);
		s.setName(req.getParameter("name"));
		
		//String s_p=req.getParameter("phone");
		//long phone=Long.parseLong(s_p);
		//s.setPhone(phone);
		s.setPhone(Long.parseLong(req.getParameter("number")));
		s.setMail(req.getParameter("email"));
		s.setBranch(req.getParameter("branch"));
		s.setLoc(req.getParameter("loc"));
		
		if(req.getParameter("password").equals(req.getParameter("confirm_password")))
		{
			s.setPassword(req.getParameter("password"));
			boolean res=sdao.insertStudent(s);
			if(res)
			{
				//out.println("<h1>Data added successfully!</h1>");
				req.setAttribute("success","Data added successfully!..");
				RequestDispatcher rd=req.getRequestDispatcher("login.jsp");
				rd.forward(req,resp);;
			}
			else
			{
				//out.println("<h1>Failed to signup</h1>");
				req.setAttribute("error","Failed to add");
				RequestDispatcher rd=req.getRequestDispatcher("signup.jsp");
				rd.forward(req,resp);
				
			}
		}
		else 
		{
			//out.println("<h1>Password mismatched</h1>");
		}
		
	}

}
