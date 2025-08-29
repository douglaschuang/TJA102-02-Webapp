package com.staff.model;

import java.util.List;

public class StaffService {
	private StaffDAO_interface dao;
	
	public StaffService() {
		dao = new StaffDAO();
	}
	
	// INSERT INTO staff (account,nickname,role,status,password, pic) VALUES (?, ?, ?, ?, ?, ?)
	public StaffVO addStaff(String account, String nickname, String role, Integer status, String password, byte[] pic) {
		StaffVO staffVO = new StaffVO();
		
		staffVO.setAccount(account);
		staffVO.setNickname(nickname);
		staffVO.setRole(role);
		staffVO.setStatus(status);
		staffVO.setPassword(password);
		staffVO.setPic(pic);
		
		dao.insert(staffVO);
		
		return staffVO;
	}

	// UPDATE staff set account=?, nickname=?, role=?, status=?, password=?, pic=? where staff_id = ?
	public StaffVO updateStaff(Integer staffId, String account, String nickname, String role, Integer status, String password, byte[] pic) {
		StaffVO staffVO = new StaffVO();
		
		staffVO.setStaffId(staffId);
		staffVO.setAccount(account);
		staffVO.setNickname(nickname);
		staffVO.setRole(role);
		staffVO.setStatus(status);
		staffVO.setPassword(password);
		staffVO.setPic(pic);
		
		dao.update(staffVO);
		
		return staffVO;
	}
	
	// DELETE FROM staff where staff_id = ?
	public void deleteStaff(Integer staffId) {
		dao.delete(staffId);
	}
	
	// SELECT staff_id,account,nickname,role,status,password,pic,update_date FROM staff where staff_id = ?
	public StaffVO getOneStaff(Integer staffId) {
		return dao.findByPrimaryKey(staffId);
	}
	
	// SELECT staff_id,account,nickname,role,status,password,pic,update_date FROM staff order by staff_id
	public List<StaffVO> getAll() {
		return dao.getAll();
	}
}
