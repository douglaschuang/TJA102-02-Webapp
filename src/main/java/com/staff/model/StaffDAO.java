package com.staff.model;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StaffDAO implements StaffDAO_interface {
	String driver = "com.mysql.cj.jdbc.Driver";
	String url = "jdbc:mysql://localhost:3306/babymate?serverTimezone=Asia/Taipei";
	String userid = "root";
	String passwd = "123456";

	private static final String INSERT_STMT = "INSERT INTO staff (account,nickname,role,status,password, pic) VALUES (?, ?, ?, ?, ?, ?)";
	private static final String GET_ALL_STMT = "SELECT staff_id,account,nickname,role,status,password,pic,update_date FROM staff order by staff_id";
	private static final String GET_ONE_STMT = "SELECT staff_id,account,nickname,role,status,password,pic,update_date FROM staff where staff_id = ?";
	private static final String DELETE = "DELETE FROM staff where staff_id = ?";
	private static final String UPDATE = "UPDATE staff set account=?, nickname=?, role=?, status=?, password=?, pic=? where staff_id = ?";
	private static final String COUNT_BY_ACC = "SELECT COUNT(staff_id) cnt FROM staff WHERE account = ?";
	private static final String COUNT_BY_ACC_EXCLUDE_STAFFID = "SELECT COUNT(staff_id) cnt FROM staff WHERE account = ? AND staff_id <> ? ";
	
	@Override
	public int CountByAccountNameExcludeSpecifiedID(String account, int staffId) {
		int rowCount = 0; // inititalize
//		StaffVO staffVO = null;
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		try {
			Class.forName(driver);
			conn = DriverManager.getConnection(url, userid, passwd);

			pstmt = conn.prepareStatement(COUNT_BY_ACC_EXCLUDE_STAFFID);
			pstmt.setString(1, account);
			pstmt.setInt(2, staffId);

			rs = pstmt.executeQuery();
			
			while (rs.next()) {
				rowCount = rs.getInt(1);
			}

		} catch (ClassNotFoundException e) {
			throw new RuntimeException("Couldn't load database driver." + e.getMessage());
		} catch (SQLException e) {
			throw new RuntimeException("A database error occured." + e.getMessage());
		} finally {
			if (pstmt != null)
				try {
					pstmt.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}

			if (conn != null)
				try {
					conn.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
		}
		return rowCount;
	}

	@Override
	public int insert(StaffVO staffVO) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		int key = 0;

		try {
			Class.forName(driver);
			conn = DriverManager.getConnection(url, userid, passwd);

			pstmt = conn.prepareStatement(INSERT_STMT, Statement.RETURN_GENERATED_KEYS);
			// INSERT INTO staff (account,nickname,role,status,password, pic)
			// VALUES (?, ?, ?, ?, ?, ?)
			pstmt.setString(1, staffVO.getAccount());
			pstmt.setString(2, staffVO.getNickname());
			pstmt.setString(3, staffVO.getRole());
			pstmt.setInt(4, staffVO.getStatus());
			pstmt.setString(5, staffVO.getPassword());
			pstmt.setBytes(6, staffVO.getPic());

			pstmt.executeUpdate();

			ResultSet rs = pstmt.getGeneratedKeys(); // 自增主鍵測試
			while (rs.next()) {
				key = rs.getInt(1);
			}

			return key;

		} catch (ClassNotFoundException e) {
			throw new RuntimeException("Couldn't load database driver. " + e.getMessage());
		} catch (SQLException e) {
			throw new RuntimeException("A database error occured. " + e.getMessage());
		} finally {
			if (pstmt != null) {
				try {
					pstmt.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}

			if (conn != null) {
				try {
					conn.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
		}
	}

	@Override
	public void update(StaffVO staffVO) {
		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			Class.forName(driver);
			conn = DriverManager.getConnection(url, userid, passwd);

			pstmt = conn.prepareStatement(UPDATE);
			// UPDATE staff set account=?, nickname=?, role=?, status=?, password=?,
			// pic=? where staff_id = ?";
			pstmt.setString(1, staffVO.getAccount());
			pstmt.setString(2, staffVO.getNickname());
			pstmt.setString(3, staffVO.getRole());
			pstmt.setInt(4, staffVO.getStatus());
			pstmt.setString(5, staffVO.getPassword());
			pstmt.setBytes(6, staffVO.getPic());
			pstmt.setInt(7, staffVO.getStaffId());

			pstmt.executeUpdate();

		} catch (ClassNotFoundException e) {
			throw new RuntimeException("Couldn't load database driver. " + e.getMessage());
		} catch (SQLException e) {
			throw new RuntimeException("A database error occured. " + e.getMessage());
		} finally {
			if (pstmt != null) {
				try {
					pstmt.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}

			if (conn != null) {
				try {
					conn.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
		}

	}

	@Override
	public void delete(Integer staffId) {
		Connection conn = null;
		PreparedStatement pstmt = null;

		try {
			Class.forName(driver);
			conn = DriverManager.getConnection(url, userid, passwd);
			pstmt = conn.prepareStatement(DELETE);
			// DELETE FROM staff where staff_id = ?
			pstmt.setInt(1, staffId);

			pstmt.executeUpdate();
		} catch (ClassNotFoundException e) {
			throw new RuntimeException("Couldn't load database driver. " + e.getMessage());
		} catch (SQLException e) {
			throw new RuntimeException("A database error occured. " + e.getMessage());
		} finally {
			if (pstmt != null)
				try {
					pstmt.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}

			if (conn != null)
				try {
					conn.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
		}

	}

	@Override
	public StaffVO findByPrimaryKey(Integer staffId) {
		StaffVO staffVO = null;
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		try {
			Class.forName(driver);
			conn = DriverManager.getConnection(url, userid, passwd);

			pstmt = conn.prepareStatement(GET_ONE_STMT);
			pstmt.setInt(1, staffId);

			rs = pstmt.executeQuery();

			while (rs.next()) {
				staffVO = new StaffVO();
				// account,nickname,role,status,password, pic
				staffVO.setStaffId(rs.getInt("staff_id"));
				staffVO.setAccount(rs.getString("account"));
				staffVO.setNickname(rs.getString("nickname"));
				staffVO.setRole(rs.getString("role"));
				staffVO.setStatus(rs.getInt("status"));
				staffVO.setPassword(rs.getString("password"));
				staffVO.setPic(rs.getBytes("pic"));
				staffVO.setUpdateDate(rs.getTimestamp("update_date"));
			}

		} catch (ClassNotFoundException e) {
			throw new RuntimeException("Couldn't load database driver." + e.getMessage());
		} catch (SQLException e) {
			throw new RuntimeException("A database error occured." + e.getMessage());
		} finally {
			if (pstmt != null)
				try {
					pstmt.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}

			if (conn != null)
				try {
					conn.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
		}

		return staffVO;
	}

	@Override
	public List<StaffVO> getAll() {
		List<StaffVO> list = new ArrayList<StaffVO>();
		StaffVO staffVO = null;

		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		try {
			Class.forName(driver);
			conn = DriverManager.getConnection(url, userid, passwd);
			pstmt = conn.prepareStatement(GET_ALL_STMT);
			rs = pstmt.executeQuery();
			
			while (rs.next()) {
				staffVO = new StaffVO();
				// account,nickname,role,status,password, pic, update_date
				staffVO.setStaffId(rs.getInt("staff_id"));
				staffVO.setAccount(rs.getString("account"));
				staffVO.setNickname(rs.getString("nickname"));
				staffVO.setRole(rs.getString("role"));
				staffVO.setStatus(rs.getInt("status"));
				staffVO.setPassword(rs.getString("password"));
				staffVO.setPic(rs.getBytes("pic"));
				staffVO.setUpdateDate(rs.getTimestamp("update_date"));
				list.add(staffVO);
			}
			
		} catch (ClassNotFoundException e) {
			throw new RuntimeException("Couldn't load database driver." + e.getMessage());
		} catch (SQLException se) {
			throw new RuntimeException("A database error occured." + se.getMessage());
		} finally {
			if (rs != null) {
				try {
					rs.close();
				} catch (SQLException e) {
					e.printStackTrace(System.err);
				}
			}

			if (pstmt != null) {
				try {
					pstmt.close();
				} catch (SQLException e) {
					e.printStackTrace(System.err);
				}
			}

			if (conn != null) {
				try {
					conn.close();
				} catch (SQLException e) {
					e.printStackTrace(System.err);
				}
			}
		}

		return list;
	}
	
	@Override
	public int CountByAccountName(String account) {
		int rowCount = 0; // inititalize
		StaffVO staffVO = null;
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		try {
			Class.forName(driver);
			conn = DriverManager.getConnection(url, userid, passwd);

			pstmt = conn.prepareStatement(COUNT_BY_ACC);
			pstmt.setString(1, account);

			rs = pstmt.executeQuery();
			
			while (rs.next()) {
				rowCount = rs.getInt(1);
			}

		} catch (ClassNotFoundException e) {
			throw new RuntimeException("Couldn't load database driver." + e.getMessage());
		} catch (SQLException e) {
			throw new RuntimeException("A database error occured." + e.getMessage());
		} finally {
			if (pstmt != null)
				try {
					pstmt.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}

			if (conn != null)
				try {
					conn.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
		}
		return rowCount;
	}

	public static void main(String[] args) {
		StaffDAO daoTest = new StaffDAO();
		StaffVO staffVO = null;
		// 測試筆數(by Account)
		int rowCount = daoTest.CountByAccountName("csr01");
		System.out.println(rowCount);
		
		// 取得單筆資料測試
//		staffVO=daoTest.findByPrimaryKey(1);
//		System.out.println(staffVO.toString());

		// 取得全部資料測試
//		List<StaffVO> list = daoTest.getAll();
//		for (int i = 0; i < list.size(); i++)
//			System.out.println(list.get(i));

		// 新增單筆資料測試
//		staffVO = new StaffVO();
//		staffVO.setAccount("tester01");
//		staffVO.setNickname("測試帳號01");
//		staffVO.setRole("測試員");
//		staffVO.setStatus(1);
//		staffVO.setPassword("passtest123");
//		byte[] pic = null;
//		File f1 = new File("C:/TJA102_WebApp/eclipse_workspace1/TJA102-02-Webapp/src/main/resources/staff/S01.png");
//		System.out.println(f1.getAbsolutePath());

		// 更新單筆資料測試
//		staffVO = new StaffVO();
//		staffVO.setStaffId(6);
//		staffVO.setAccount("tester02");
//		staffVO.setNickname("測試帳號02");
//		staffVO.setRole("客服");
//		staffVO.setStatus(0);
//		staffVO.setPassword("passtest456");
//		byte[] pic = null;
//		File f1 = new File("C:/TJA102_WebApp/eclipse_workspace1/TJA102-02-Webapp/src/main/resources/staff/S02.png");
//		
//		try {
//			FileInputStream ifs = new FileInputStream(f1);
//			pic = ifs.readAllBytes();
//			staffVO.setPic(pic);
//			ifs.close();
//		} catch (FileNotFoundException e) {
//			e.printStackTrace();
//		} catch (IOException e) {
//			e.printStackTrace();
//		}

//		int key = daoTest.insert(staffVO);
//		System.out.println("新增完成, pk (staffId)=" + key);
//		daoTest.update(staffVO);
//		System.out.println("更新完成");
//		daoTest.delete(7); // 資料刪除測試
//		System.out.println("刪除完成");
	}

}
