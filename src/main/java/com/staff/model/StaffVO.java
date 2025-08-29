package com.staff.model;

import java.sql.Timestamp;
import java.util.Base64;
//import jakarta.persistence.*;

//@Entity
//@Table(name = "staff")
public class StaffVO implements java.io.Serializable {
	private static final long serialVersionUID = 1L;

	@Override
	public String toString() {
		return "StaffVO [staffId=" + staffId + ", account=" + account + ", "
				+ "nickname=" + nickname + ", role=" + role + ", "
				+ "status=" + status + ", password=" + password + ", "
				+ "updateDate=" + updateDate + "]";
	}
	
	//@Id
    //@GeneratedValue(strategy = GenerationType.IDENTITY)
    //@Column(name = "staff_id")
	private Integer staffId; // 員工ID
	
	//@Column(name = "account")
	private String account; // 登入帳號
	
	//@Column(name = "nickname")
	private String nickname; // 暱稱
	
	//@Column(name = "role")
	private String role; // 角色
	
	//@Column(name = "status")
	private Integer status; // 狀態 0: 停用, 1: 啟用',
	
	//@Column(name = "password")
	private String password; // 密碼
	
	//@Lob
	//@Column(name = "pic")
    private byte[] pic; // 頭像
    
    //@Column(name = "update_date")
    private Timestamp updateDate; // 更新時間
    
    // 預設建構子
    public StaffVO() {}
    
	public Integer getStaffId() {
		return staffId;
	}
	public void setStaffId(Integer staffId) {
		this.staffId = staffId;
	}
	public String getAccount() {
		return account;
	}
	public void setAccount(String account) {
		this.account = account;
	}
	public String getNickname() {
		return nickname;
	}
	public void setNickname(String nickname) {
		this.nickname = nickname;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public Integer getStatus() {
		return status;
	}
	public void setStatus(Integer status) {
		this.status = status;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public byte[] getPic() {
		return pic;
	}
	public void setPic(byte[] pic) {
		this.pic = pic;
	}
	public Timestamp getUpdateDate() {
		return updateDate;
	}
	public void setUpdateDate(Timestamp updateDate) {
		this.updateDate = updateDate;
	}
	
	//@Transient
	public String getBase64Pic() {
        if (pic != null) {
            return Base64.getEncoder().encodeToString(pic);  // 將 byte[] 轉換為 Base64 字串
        }
        return null;
    }

}
