<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>addStaff.jsp</title>
<style>
body {
	/*         background-color: #F0EAD6; */
	/*         font-family: Arial, sans-serif; */
	/*         color: #5A3E1B;  */
	/*         margin: 30px; */
	
}

h2 {
	text-align: center;
	/*         color: #C19A6B; */
	/*         margin-bottom: 30px; */
}

form {
	/*         background-color: #87CEEB;  */
	max-width: 450px;
	margin: 0 auto;
	padding: 25px 30px;
	border: 3px solid #C19A6B;
	/*         border-radius: 10px; */
	/*         box-shadow: 0 0 8px rgba(193,154,107,0.5); */
}

label {
	display: block;
	margin-bottom: 6px;
	font-weight: bold;
}

input[type="text"], input[type="password"], input[type="number"], input[type="select"]
	input[type="file"] {
	width: 100%;
	padding: 8px 10px;
	margin-bottom: 20px;
	border: 2px solid #C19A6B;
	border-radius: 6px;
	font-size: 1rem;
	box-sizing: border-box;
	color: #5A3E1B;
}

input[type="submit"] {
	background-color: #C19A6B;
	border: none;
	color: white;
	font-weight: bold;
	padding: 10px 18px;
	width: 100%;
	border-radius: 6px;
	cursor: pointer;
	font-size: 1.1rem;
	transition: background-color 0.3s ease;
}

input[type="submit"]:hover {
	background-color: #5A3E1B;
}

select {
	width: 100%;
	padding: 8px 10px;
	margin-bottom: 20px;
	border: 2px solid #C19A6B;
	border-radius: 6px;
	font-size: 1rem;
	box-sizing: border-box;
	color: #5A3E1B;
}

#preview-container {
	text-align: center;
	margin-top: 10px;
}

#preview {
	max-width: 200px;
	height: auto;
	display: inline-block;
	border: 1px solid #ccc;
	padding: 5px;
}
</style>
</head>
<body>
<%-- 錯誤表列 --%>
<c:if test="${not empty errorMsgs}">
	<font style="color:red">請修正以下錯誤:</font>
	<ul>
	    <c:forEach var="message" items="${errorMsgs}">
			<li style="color:red">${message}</li>
		</c:forEach>
	</ul>
</c:if>

	<h2>員工資料</h2>
	<form action="${pageContext.request.contextPath}/staff/addStaff"
		method="post" enctype="multipart/form-data">
		
		員工帳號: <input type="text" name="staff_account" value="${staffVO.account}"
			pattern="[A-Za-z0-9]+" title="僅允許數字或英文大小寫"
			placeholder="請輸入員工帳號(僅允許數字或英文大小寫)"
			minlength=3 maxlength=20 required /><br /> 
		員工暱稱: <input type="text" name="staff_nickname" value="${staffVO.nickname}"
			placeholder="請輸入員工暱稱"
			minlength=3 maxlength=20 required /><br /> 
		帳號密碼: <input type="password" name="staff_password" value="${staffVO.password}" 
			placeholder="請設定密碼"
			minlength=6 maxlength=20 required /><br /> 
		角色: <input type="text" name="staff_role" value="${staffVO.role}" 
			placeholder="請輸入角色類型"
			minlength=3 maxlength=20 required /><br /> 
		帳號狀態: <select name="staff_status" required>
				<option value="1" ${staffVO.status == 1 ? 'selected' : ''}>啟用</option>
  				<option value="0" ${staffVO.status == 0 ? 'selected' : ''}>停用</option>
<!--   				<option value="1" selected>啟用</option> -->
<!--   				<option value="0">停用</option> -->
			 </select><br /> <br /> 
		員工大頭貼: <input type="file" name="imageInput" id="imageInput" accept="image/*" /><br />
		<div id="preview-container">
<!-- 			<img id="preview" src="" alt="尚未選擇圖片" /> -->
				<img id="preview" src="data:image/jpeg;base64,${staffVO.base64Pic}" alt="尚未選擇圖片" />
		</div>
		<br/>
		<input type="submit" value="insert" />
		
		<p></p>
		<div align="center"><a href="select_page.jsp">回首頁</a></div>
	</form>
	
	
	<script>
		// javascript: 讀取選擇的圖片檔案並顯示於頁面
		document.getElementById('imageInput').addEventListener('change',function(event) {
			const file = event.target.files[0];
			if (!file)
				return;

			const reader = new FileReader();
			reader.readAsDataURL(file); // 讀取圖案內容
			reader.onload = function(e) {
				document.getElementById('preview').src = e.target.result;
				document.getElementById('preview').alt = "已載入圖片："+ file.name;
			};
			reader.onerror = function() {
				alert("讀取圖片時發生錯誤！");
			};
		});
	</script>
</body>
</html>