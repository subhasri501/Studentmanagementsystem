<%@page import="dbconnections.studentdbconnection"%>
<%@page import="java.util.List"%>
<%@page import="models.student"%>

<%@page import="dao.studentdao"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<button>
		<a href="studentregistration.jsp">Add Student</a>
	</button>
	<table border="1">
		<thead>
			<tr>
				<th>student Id</th>
				<th>student Name</th>
				<th>student email</th>
				<th>student Branch</th>
				<th>student section</th>
				<th>student Mobile number</th>
				<th>gender</th>
				<th>Actions</th>
			</tr>
		</thead>
		<tbody>
			<%
			studentdao dao = new studentdao(studentdbconnection.getconnection());
			List<student> li = dao.getAllstudents();
			for (student s : li) {
			%>
			<tr>
				<td><%=s.getStudentId()%></td>
				<td><%=s.getStudentName()%></td>
				<td><%=s.getStudentemail()%></td>
				<td><%=s.getStudentBranch()%></td>
				<td><%=s.getStudentSection()%></td>
				<td><%=s.getStudentMobilenumber()%></td>
				<td><%=s.getGender()%></td>
				<td>
					<button>edit</button>
					<button><a href="delete?studentId=<%=s.getStudentId()%>">delete</a></button>
				</td>
			</tr>
			<%
			}
			%>
		</tbody>
	</table>

</body>
</html>