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

@WebServlet("/ResetPassword")
public class forgotPass extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		StudentDAOImpl sdao=new StudentDAOImpl();
		//PrintWriter out=resp.getWriter();//abstract class present in java.io package 
		String mail=(req.getParameter("email"));
		long pass=Long.parseLong(req.getParameter("phone"));
		Student res= sdao.getStudent( pass,mail);
		if(res!=null)
		{
			if(req.getParameter("newpass").equals(req.getParameter("confirmpass")))
			{
				res.setPassword(req.getParameter("newpass"));
				boolean result=sdao.updateStudent(res);
				if(result)
				{
					//out.println("<h1>Password update successfully!....</h1>");
					req.setAttribute("success", "Password upadated successfully!!!");
					RequestDispatcher rd=req.getRequestDispatcher("login.jsp");
					rd.forward(req, resp);
				}
				else
				{
					//out.println("<h1>Failed to reset password!....</h1>");
					req.setAttribute("error", "Failed to upadate!");
					RequestDispatcher rd=req.getRequestDispatcher("forgotPass.jsp");
					rd.forward(req, resp);
				}
				
			}
			else
			{
				req.setAttribute("failpass", "Password to mistached!");
				RequestDispatcher rd=req.getRequestDispatcher("forgotPass.jsp");
				rd.forward(req, resp);
			}
			
		}
		else
		{
			req.setAttribute("failpass", "Invalid phone number or mail ");
			RequestDispatcher rd=req.getRequestDispatcher("forgotPass.jsp");
			rd.forward(req, resp);
		}
	}

}
