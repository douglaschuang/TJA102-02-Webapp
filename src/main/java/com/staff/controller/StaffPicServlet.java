package com.staff.controller;

import java.io.IOException;
import java.io.InputStream;

import com.staff.model.StaffDAO;
import com.staff.model.StaffVO;

import jakarta.servlet.ServletException;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// 取得指定StaffId的大頭貼 staffVO.pic
public class StaffPicServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        res.setContentType("image/jpeg"); // or "image/png" depending on your image type
        ServletOutputStream out = res.getOutputStream();

        try {
            Integer StaffId = Integer.valueOf(req.getParameter("staffId"));
            StaffDAO dao = new StaffDAO();
            StaffVO staffVO= dao.findByPrimaryKey(StaffId);

            byte[] picBytes = staffVO.getPic();

            if (picBytes != null && picBytes.length > 0) {
                out.write(picBytes);
            } else {
                // Default image if avatar is null
//                InputStream in = getServletContext().getResourceAsStream("/images/default-avatar.png");
//                byte[] buffer = new byte[4096];
//                int length;
//                while ((length = in.read(buffer)) != -1) {
//                    out.write(buffer, 0, length);
//                }
//                in.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            out.close();
        }
	
	}

}
