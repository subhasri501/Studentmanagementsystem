package servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.studentdao;
import dbconnections.studentdbconnection;

import models.student;
@WebServlet("/studentregistration")

public class studentupdate extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		Long studentId = Long.parseLong(req.getParameter("studentId"));
		String studentName = req.getParameter("studentName");
		String studentemail = req.getParameter("studentemail");
		String studentBranch = req.getParameter("studentBranch");
		String StudentSection = req.getParameter("StudentSection");
		Long studentMobilenumber = Long.parseLong(req.getParameter("StudentMobilenumber"));
		boolean gender = Boolean.parseBoolean(req.getParameter("gender"));
		student s = new student(studentId, studentName, studentemail, studentBranch, StudentSection, studentMobilenumber, gender);
		studentdao dao = new studentdao(studentdbconnection.getconnection());
		boolean f = dao.addstudent(s);
		if(f) {
			resp.sendRedirect("studentdashboard.jsp");
		}else {
			resp.sendRedirect("studentupdate.jsp");
		}
	}

}
