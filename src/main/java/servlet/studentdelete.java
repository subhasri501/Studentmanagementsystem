package servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.studentdao;
import dbconnections.studentdbconnection;
@WebServlet("delete") 

public class studentdelete extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		Long studentId = Long.parseLong(req.getParameter("studentId"));
				studentdao dao=new studentdao(studentdbconnection.getconnection());
				boolean f=dao.deleteStudent(studentId);
				if(f) {
					resp.sendRedirect("studentdashboard.jsp");
				}else {
					resp.sendRedirect("studentdashboard.jsp");
				}
	} {
		
	}

}
