package in.pentagon.studentApp.servlets;

import java.io.IOException;

import in.pentagon.studentApp.dao.StudentDAOImpl;
import in.pentagon.studentApp.dto.Student;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@WebServlet("/update")
public class update extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		StudentDAOImpl sdao=new StudentDAOImpl();
		HttpSession ss=req.getSession(false);
		Student s=(Student)ss.getAttribute("Student");
		if(s!=null) 
		{
		s.setName(req.getParameter("user"));
		s.setBranch(req.getParameter("branch"));
		s.setLoc(req.getParameter("loc"));
		s.setMail(req.getParameter("mail"));
		s.setPhone(Long.parseLong(req.getParameter("phone")));
		boolean result=sdao.updateStudent(s);
		if(result)
		{
			req.setAttribute("Student", s);
			req.setAttribute("success", "Data updated succesfully!!!...");
			RequestDispatcher rd=req.getRequestDispatcher("Dashboard.jsp");
			rd.forward(req, resp);
		}
		else
		{
			req.setAttribute("error", "Fail to update!...");
			RequestDispatcher rd=req.getRequestDispatcher("updateUser.jsp");
			rd.forward(req, resp);
			
		}
		}
		else
		  {
			  req.setAttribute("error","session expired!!...");
			  RequestDispatcher rd=req.getRequestDispatcher("login.jsp");
			  rd.forward(req,resp);
		  }
	}

}
