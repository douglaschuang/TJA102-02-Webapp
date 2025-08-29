<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<html>
<head>
<title>BabyMate Staff: Home</title>

<style>
  table#table-1 {
	width: 450px;
	background-color: #CCCCFF;
	margin-top: 5px;
	margin-bottom: 10px;
    border: 3px ridge Gray;
    height: 80px;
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

</head>
<body bgcolor='white'>

<table id="table-1">
   <tr><td><h3>BabyMate Staff: Home</h3><h4>( MVC )</h4></td></tr>
</table>

<p>This is the Home page for BabyMate Staff: Home</p>

<h3>資料查詢:</h3>
	
<%-- 錯誤表列 --%>
<c:if test="${not empty errorMsgs}">
	<font style="color:red">請修正以下錯誤:</font>
	<ul>
	    <c:forEach var="message" items="${errorMsgs}">
			<li style="color:red">${message}</li>
		</c:forEach>
	</ul>
</c:if>

<ul>
  <li><a href='listAllStaff.jsp'>List</a> all Staffs.  <br><br></li>
  
  
  <li>
    <FORM METHOD="post" ACTION="staff.do" >
        <b>輸入員工ID (如1):</b>
        <input type="number" name="staffId" step=1 placeholder="請輸入正整數">
        <input type="hidden" name="action" value="getOne_For_Display">
        <input type="submit" value="送出">
    </FORM>
  </li>

  <jsp:useBean id="staffSvc" scope="page" class="com.staff.model.StaffService" />
   
  <li>
     <FORM METHOD="post" ACTION="staff.do" >
       <b>選擇員工ID:</b>
       <select size="1" name="staffId">
         <c:forEach var="staffVO" items="${staffSvc.all}" > 
          <option value="${staffVO.staffId}">${staffVO.staffId}
         </c:forEach>   
       </select>
       <input type="hidden" name="action" value="getOne_For_Display">
       <input type="submit" value="送出">
    </FORM>
  </li>
  
  <li>
     <FORM METHOD="post" ACTION="staff.do" >
       <b>選擇帳號:</b>
       <select size="1" name="staffId">
         <c:forEach var="staffVO" items="${staffSvc.all}" > 
          <option value="${staffVO.staffId}">${staffVO.account}
         </c:forEach>   
       </select>
       <input type="hidden" name="action" value="getOne_For_Display">
       <input type="submit" value="送出">
     </FORM>
  </li>
</ul>


<h3>員工管理</h3>

<ul>
  <li><a href='addStaff.jsp'>Add</a> a new Staff.</li>
</ul>

</body>
</html>