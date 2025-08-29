package com.staff.controller;

import java.io.IOException;
import java.util.LinkedList;
import java.util.List;

import com.staff.model.StaffService;
import com.staff.model.StaffVO;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class StaffServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		doPost(req, res);
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		req.setCharacterEncoding("UTF-8");
		String action = req.getParameter("action");
		
		// 新增: addStaff.jsp
		// 修改: updateStaff.jsp
		// 單一查詢 (StaffId)
		if ("getOne_For_Display".equals(action)) { // 來自select_page.jsp的請求
			
			List<String> errorMsgs = new LinkedList<String>();
			// Store this set in the request scope, in case we need to
			// send the ErrorPage view.
			req.setAttribute("errorMsgs", errorMsgs);
			
			/***************************1.接收請求參數***************************************/
			String str = req.getParameter("staffId");
			if (str == null || (str.trim()).length() == 0) {
				errorMsgs.add("請輸入員工ID");
			}
			// Send the use back to the form, if there were errors
			if (!errorMsgs.isEmpty()) {
				RequestDispatcher failureView = req
						.getRequestDispatcher("/staff/select_page.jsp");
				failureView.forward(req, res);
				return;//程式中斷
			}
			
			/***************************2.開始查詢資料***************************************/
			StaffService staffSvc = new StaffService();
			StaffVO staffVO = staffSvc.getOneStaff(Integer.valueOf(str));
			if (staffVO == null) {
				errorMsgs.add("查無資料");
			}
			// Send the use back to the form, if there were errors
			if (!errorMsgs.isEmpty()) {
				RequestDispatcher failureView = req
						.getRequestDispatcher("/staff/select_page.jsp");
				failureView.forward(req, res);
				return;//程式中斷
			}
			/***************************3.查詢完成,準備轉交(Send the Success view)***********/	
			req.setAttribute("staffVO", staffVO); // 資料庫取出的staffVO物件,存入req
			String url = "/staff/listOneStaff.jsp";
			RequestDispatcher successView = req.getRequestDispatcher(url); // 成功轉交 listOneStaff.jsp
			successView.forward(req, res);
		}
		
		// 單一修改
		if ("getOne_For_Update".equals(action)) { // 來自listAllStaff.jsp的請求
			List<String> errorMsgs = new LinkedList<String>();
			// Store this set in the request scope, in case we need to
			// send the ErrorPage view.
			req.setAttribute("errorMsgs", errorMsgs);
			
			/***************************1.接收請求參數***************************************/
			Integer staffId = Integer.valueOf(req.getParameter("staffId"));
			
			/***************************2.開始查詢資料***************************************/
			StaffService staffSvc = new StaffService();
			StaffVO staffVO = staffSvc.getOneStaff(staffId);		
			
			/***************************3.查詢完成,準備轉交(Send the Success view)***********/	
			req.setAttribute("staffVO", staffVO);         // 資料庫取出的staffVO物件,存入req
			String url = "/staff/updateStaff.jsp"; // 轉交給updateStaff.jsp頁面編輯
			RequestDispatcher successView = req.getRequestDispatcher(url); // 成功轉交updateStaff.jsp
			successView.forward(req, res);
		}
		
		// 單一刪除
		if ("delete".equals(action)) { // 來自listAllStaff.jsp
			/***************************1.接收請求參數***************************************/
			List<String> errorMsgs = new LinkedList<String>();
			req.setAttribute("errorMsgs", errorMsgs);
			/***************************2.開始查詢資料***************************************/
			
			Integer staffId = Integer.valueOf(req.getParameter("staffId")); // 從req取得staffId參數
			StaffService staffSvc = new StaffService();
			staffSvc.deleteStaff(staffId);
			
			/***************************3.刪除完成,準備轉交(Send the Success view)***********/	
			String url = "/staff/listAllStaff.jsp";
			RequestDispatcher successView = req.getRequestDispatcher(url);
			successView.forward(req, res);

		}
	}

}
