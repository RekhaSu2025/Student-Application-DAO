package in.pentagon.studentApp.dao;
//jdbc logic 

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import in.pentagon.studentApp.connection.Connector;
import in.pentagon.studentApp.dto.Student;

public class StudentDAOImpl implements studentDAO
{
     private Connection con;
     public StudentDAOImpl()
     {
    	 //this.con=Connector.requestConnection();
    	 this.con = Connector.requestConnection();

     }
     
	@Override
	public boolean insertStudent(Student s) {
		// TODO Auto-generated method stub
		PreparedStatement ps=null;
		String query="INSERT INTO STUDENT VALUES(0,?,?,?,?,?,?,SYSDATE())";
		int i=0;
		try {
			ps=con.prepareStatement(query);
			ps.setString(1, s.getName());
			ps.setLong(2, s.getPhone());
			ps.setString(3, s.getMail());
			ps.setString(4, s.getBranch());
			ps.setString(5, s.getLoc());
			ps.setString(6, s.getPassword());
			i=ps.executeUpdate();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if(i>0) {
			return true;
		}
		else {
		    return false;
		}
		
	}

	@Override
	public boolean updateStudent(Student s) {
		// TODO Auto-generated method stub
		PreparedStatement  ps=null;
		int i=0;
		String q="UPDATE student  SET NAME=?,PHONE=?,MAIL=?,BRANCH=?,LOC=?,PASSWORD=?, DATE=SYSDATE()  WHERE ID=? ";
		
		try {
			ps=con.prepareStatement(q);
			ps.setString(1, s.getName());
			ps.setLong(2,s.getPhone());
			ps.setString(3, s.getMail());
			ps.setString(4, s.getBranch());
			ps.setString(5, s.getLoc());
			ps.setString(6, s.getPassword());
			ps.setInt(7, s.getId());
			i=ps.executeUpdate();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if(i>0)
		{
			return true;
		}
		else {
		return false;
		}
	}

	@Override
	public boolean deleteStudent(int id) {
		// TODO Auto-generated method stub
		PreparedStatement ps=null;
		
		int i=0;
		String q="DELETE from STUDENT WHERE ID=?";
		
		try {
			ps=con.prepareStatement(q);
			ps.setInt(1,id);
			i=ps.executeUpdate();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if(i>0) {
			return true;}
		else
		{
		return false;
		}
	}

	@Override
	public Student getStudent(String mail, String password) {
		// TODO Auto-generated method stu
        PreparedStatement p=null;
        Student s=null;
        String q="select * from Student where mail =? and password=?";
		try {
			p=con.prepareStatement(q);
			p.setString(1,mail);
			p.setString(2, password);
			ResultSet rs=p.executeQuery();
			while(rs.next())
			{
				s=new Student();
				s.setId(rs.getInt("id"));
				s.setName(rs.getString("name"));
				s.setPhone(rs.getLong("phone"));
				s.setBranch(rs.getString("branch"));
				s.setMail(rs.getString("mail"));
				s.setLoc(rs.getString("loc"));
				//s.setPassword(rs.getString("password"));
				s.setDate(rs.getString("date"));
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return s;
	}

	@Override
	public Student getStudent(long phone, String mail) {
		// TODO Auto-generated method stub
		Student s=null;
		PreparedStatement p=null;
		String query="Select * from Student where Phone=? and mail=?";
		try {
			p=con.prepareStatement(query);
			p.setLong(1,phone);
			p.setString(2,mail);
			ResultSet rs=p.executeQuery();
			while(rs.next())//to iterate the data from table
			{
				s=new Student();
				s.setId(rs.getInt("id"));
				s.setName(rs.getString("name"));
				s.setPhone(rs.getLong("phone"));
				s.setBranch(rs.getString("branch"));
				s.setMail(rs.getString("mail"));
				s.setLoc(rs.getString("loc"));
				s.setPassword(rs.getString("password"));
				s.setDate(rs.getString("date"));
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return s;
	}

	@Override
	public ArrayList<Student> getStudent(String name) {
		// TODO Auto-generated method stub
		PreparedStatement ps=null;
		Student s=null;
		ArrayList<Student> sArry=new ArrayList<>();
		String q="SELECT * FROM STUDENT WHERE NAME=?";
		try {
			ps=con.prepareStatement(q);
			ps.setString(1, name);
		    ResultSet rs=ps.executeQuery();
		    while(rs.next()) {
				s=new Student();
				s.setId(rs.getInt("id"));
				s.setName(rs.getString("name"));
				s.setPhone(rs.getLong("phone"));
				s.setBranch(rs.getString("branch"));
				s.setMail(rs.getString("mail"));
				s.setLoc(rs.getString("loc"));
				s.setPassword(rs.getString("password"));
				s.setDate(rs.getString("date"));
				sArry.add(s);
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return sArry;
	}

	@Override
	public ArrayList<Student> getStudent() {
		// TODO Auto-generated method stub
		ArrayList<Student> sList=new ArrayList<>();//arraylist object
		Student s=null;
		PreparedStatement ps=null;
		String q="SELECT * FROM STUDENT";
		try {
			ps=con.prepareStatement(q);
			ResultSet rs=ps.executeQuery();
			while(rs.next()) {
				s=new Student();
				s.setId(rs.getInt("id"));
				s.setName(rs.getString("name"));
				s.setPhone(rs.getLong("phone"));
				s.setBranch(rs.getString("branch"));
				s.setMail(rs.getString("mail"));
				s.setLoc(rs.getString("loc"));
				s.setPassword(rs.getString("password"));
				s.setDate(rs.getString("date"));
				sList.add(s);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return sList;
	}
	//toString() 

	
	/*public boolean resetPassword(Student s) {
		// TODO Auto-generated method stub
		PreparedStatement ps=null;
		int i=0;
		String query="UPDATE STUDENT SET PASSWORD=? WHERE MAIL=? AND PHONE=?";
		try {
			ps=con.prepareStatement(query);
			ps.setString(1,s.getPassword());
			ps.setString(2,s.getMail());
			ps.setLong(3,s.getPhone());
			i=ps.executeUpdate();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if(i>0) {
		   return true;}
		else {
			return false;}
	}*/
	
  
}
