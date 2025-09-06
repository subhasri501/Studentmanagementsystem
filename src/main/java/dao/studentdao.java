package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import models.student;

public class studentdao {
	private Connection conn;

	public studentdao(Connection conn) {
		super();
		this.conn = conn;
	}
	
	public boolean addstudent(student S) {
	   boolean f = false;
	   try {
		   String sql="insert into students(StudentId, studentName,studentemail, studentBranch ,sudentsection ,studentMobilenumber ,gender) values(?,?,?,?,?,?,?) ";
		   PreparedStatement pmst = conn.prepareStatement(sql);
		   	pmst.setLong(1,S.getStudentId());
		    pmst.setString(2,S.getStudentName());
		    pmst.setString(3,S.getStudentemail());
		    pmst.setString(4,S.getStudentBranch());
		    pmst.setString(5,S.getStudentSection());
		    pmst.setLong(6, S.getStudentMobilenumber());
		    pmst.setBoolean(7, S.getGender());
		   int i= pmst.executeUpdate();
		   if( i == 1) {
			   f = true;
			   
			   
		   }
	} catch (Exception e) {
		e.printStackTrace();
		
	}
	   return f;
	   }
	public List<student> getAllstudents(){
		List<student> li = new ArrayList<student>();
		student s =null;
		try {
			String sql = "select * from students";
			PreparedStatement pmst = conn.prepareStatement(sql);
			ResultSet rs = pmst.executeQuery();
			while(rs.next()) {
				s = new student();
				s.setStudentId(rs.getLong("studentId"));
				s.setStudentName(rs.getString("studentName"));
				s.setStudentemail(rs.getString("studentemail"));
				s.setStudentBranch(rs.getString("studentbranch"));
				s.setStudentSection(rs.getString("studentsection"));
				s.setStudentMobilenumber(rs.getLong("studentMobilenumber"));
				s.setGender(rs.getBoolean("gender"));
				li.add(s);
				
				
			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
			
		}
		return li;
	}
	public student getById(long studentId) {
		student s = null;
		try {
			String sql = "select * from students where studentId = ?";
			PreparedStatement pmst = conn.prepareStatement(sql);
			pmst.setLong(1, studentId);
			ResultSet rs = pmst.executeQuery();
			while(rs.next()) {
				s = new student();
				s.setStudentId(rs.getLong("studentId"));
				s.setStudentName(rs.getString("studentName"));
				s.setStudentemail(rs.getString("studentemail"));
				s.setStudentBranch(rs.getString("studentbranch"));
				s.setStudentSection(rs.getString("studentsection"));
				s.setStudentMobilenumber(rs.getLong("studentMobilenumber"));
				s.setGender(rs.getBoolean("gender"));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return s;
	}
	
	public boolean deleteStudent(long studentId) {
		boolean f = false;
		try {
			String sql = "delete from students where studentId = ?";
			PreparedStatement pmst = conn.prepareStatement(sql);
			pmst.setLong(1, studentId);
			int i = pmst.executeUpdate();
			if( i == 1) {
				f = true;
			}
			pmst.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return f;
	}
	public boolean updatestudent(student S) {
		boolean f = false;
		try {
			String sql = "update students set studentname=?,studentemail=?,studentbranch=?,studentsection=?,studentMobilenumber=?,gender=? where studentid =?";
			PreparedStatement pmst=conn.prepareStatement(sql);
		    pmst.setLong(1,S.getStudentId());
		    pmst.setString(2,S.getStudentName());
		    pmst.setString(3,S.getStudentemail());
		    pmst.setString(4,S.getStudentBranch());
		    pmst.setString(5,S.getStudentSection());
		    pmst.setLong(6, S.getStudentMobilenumber());
		    pmst.setBoolean(7, S.getGender());
		    int i = pmst.executeUpdate();
		    if(i==1 ) {
				f= true;
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			
		}
		return f;
}
	
}