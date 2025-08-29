package com.staff.model;

import java.util.List;

public interface StaffDAO_interface {
    public int insert(StaffVO staffVO); // 新增單筆
    public void update(StaffVO staffVO); // 更新單筆
    public void delete(Integer staffId); // 刪除單筆by StaffID
    public StaffVO findByPrimaryKey(Integer staffId); // 查找單筆by StaffID
    public List<StaffVO> getAll(); // 查找全部
    
    public int CountByAccountName(String account); // account須為unique, 0: 目前無該account名稱
    public int CountByAccountNameExcludeSpecifiedID(String account, int staffId); // 更新時使用, 除了指定StaffID外, 其他staff是否已經有相同account
}
