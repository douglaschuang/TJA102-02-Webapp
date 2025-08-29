package com.staff.controller;

import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedList;
import java.util.List;

import com.staff.model.StaffDAO;
import com.staff.model.StaffVO;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

// 處理 multipart 上傳
@MultipartConfig
public class UpdateStaffServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private StaffDAO staffDAO = new StaffDAO();

    // reply staff data for update
    @Override
	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
    	this.doPost(req, res);
	}

    @Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        
        List<String> errorMsgs = new LinkedList<String>();
		// Store this set in the request scope, in case we need to
		// send the ErrorPage view.
		req.setAttribute("errorMsgs", errorMsgs);

        Integer staff_Id = Integer.valueOf(req.getParameter("staff_id"));
        String staff_account = req.getParameter("staff_account");
        String staff_nickname = req.getParameter("staff_nickname");
        String staff_password = req.getParameter("staff_password");
        String staff_role = req.getParameter("staff_role");
        Integer staff_status = 0;  // 預設不啟用
        try {
            staff_status = Integer.parseInt(req.getParameter("staff_status"));
        } catch (NumberFormatException e) {
            // use default status = 0
        }

        byte[] picBytes = null;
        Part picPart = req.getPart("imageInput");
        if (picPart != null && picPart.getSize() > 0) {
        	// 有選擇新的大頭照
            try (InputStream is = picPart.getInputStream()) {
                picBytes = is.readAllBytes();
            }
        } else {
        	// 更新時若未選擇新檔案, 則重新載入原有大頭照
        	StaffVO staffVOPic = staffDAO.findByPrimaryKey(staff_Id);
        	picBytes = staffVOPic.getPic();
        }

        // 將資料寫入VO
        StaffVO staffVO = new StaffVO();
        staffVO.setStaffId(staff_Id);
        staffVO.setAccount(staff_account);
        staffVO.setNickname(staff_nickname); 
        staffVO.setPassword(staff_password);
        staffVO.setRole(staff_role);
        staffVO.setStatus(staff_status);
        staffVO.setPic(picBytes);
        
        // 檢查account是否重複 (不得重複-Unique Key)
     	if (staffDAO.CountByAccountNameExcludeSpecifiedID(staff_account, staff_Id) >= 1) {
     		errorMsgs.add("帳號("+staff_account+")已經存在");
     	}
     	// Send the use back to the form, if there were errors
     	if (!errorMsgs.isEmpty()) {
     		req.setAttribute("staffVO", staffVO); // 將VO傳回
     		RequestDispatcher failureView = req
     					.getRequestDispatcher("/staff/updateStaff.jsp");
     		failureView.forward(req, res);
     		return;//程式中斷
     	}

     	// 更新資料庫staff表格
        try {
            staffDAO.update(staffVO);
            res.sendRedirect("select_page.jsp"); // redirect to success page or list page
        } catch (Exception e) {
            e.printStackTrace();
            req.setAttribute("errorMsg", "Failed to add staff: " + e.getMessage());
            req.getRequestDispatcher("select_page.jsp").forward(req, res);
        }
    }
}
