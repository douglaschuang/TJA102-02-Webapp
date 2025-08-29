<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.staff.model.*"%>
<%-- 此頁暫練習採用 Script 的寫法取值 --%>

<%
  StaffVO staffVO = (StaffVO) request.getAttribute("staffVO"); //StaffServlet.java(Controller), 存入req的staffVO物件
%>

<html>
<head>
<title>員工資料 - listOneStaff.jsp</title>

<style>
  table#table-1 {
	background-color: #CCCCFF;
    border: 2px solid black;
    text-align: center;
  }
  table#table-1 h4 {
    color: red;
    display: block;
    margin-bottom: 1px;
  }
  h4 {
    color: blue;
    display: inline;
  }
</style>

<style>
  table {
	width: 600px;
	background-color: white;
	margin-top: 5px;
	margin-bottom: 5px;
  }
  table, th, td {
    border: 1px solid #CCCCFF;
  }
  th, td {
    padding: 5px;
    text-align: center;
  }
</style>

</head>
<body bgcolor='white'>

<h4>此頁暫練習採用 Script 的寫法取值:</h4>
<table id="table-1">
	<tr><td>
		 <h3>員工資料 - listOneStaff.jsp</h3>
		 <h4><a href="select_page.jsp"><img src="images/back1.gif" width="100" height="32" border="0">回首頁</a></h4>
	</td></tr>
</table>

<table>
	<tr>
		<th>員工ID</th>
		<th>登入帳號</th>
		<th>暱稱</th>
		<th>角色</th>
		<th>狀態</th>
		<th>密碼</th>
		<th>頭像</th>
	</tr>
	<tr>
		<td><%=staffVO.getStaffId()%></td>
		<td><%=staffVO.getAccount()%></td>
		<td><%=staffVO.getNickname()%></td>
		<td><%=staffVO.getRole()%></td>
		<td><%=staffVO.getStatus()%></td>
		<td><%=staffVO.getPassword()%></td>
		<td><img src="${pageContext.request.contextPath}/staff/staffpic.do?staffId=${staffVO.staffId}"
					width="80" height="80" /></td>
	</tr>
</table>

</body>
</html>