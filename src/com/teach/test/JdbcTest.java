package com.teach.test;

import java.sql.Connection;
import java.util.List;

import com.teach.bean.Student;
import com.teach.bean.User;
import com.teach.dao.StudentDao;
import com.teach.dao.UserDao;
import com.teach.utils.JDBCUtil;

public class JdbcTest {
	public static void main(String[] args) {

		// 测试数据库连接
		try {
			Connection conn = JDBCUtil.getConnection();
			System.out.println(" 数据库连接状态：" + (conn.isClosed()  ? "关闭" : "正常"));
		} catch (Exception e) {
			e.printStackTrace();
		}

//		// 测试
//		UserDao ud = new UserDao();
//		User u = new User("zhangsan","111111111@qq.com","m123");
//		ud.saveUserInfo(u);
//
//		// 根据用户名获取用户信息
//		User us = ud.getUserInfo(u.getUsername());
//		System.out.println("邮箱："+us.getEmail()+"密码："+us.getPassword());



		// 测试学生信息查询
		StudentDao studentDao = new StudentDao();
		List<Student> students = studentDao.selectAllSudentInfo();

		// 输出查询结果
		if (students != null && !students.isEmpty())  {
			System.out.println("\n=======  学生信息列表 =======");
			for (Student s : students) {
				System.out.println(
						"学号：" + s.getId()  +
								" | 姓名：" + s.getName()  +
								" | 班级：" + s.getClassName()  +
								" | 性别：" + s.getGender()  +
								" | 学分：" + s.getCredit()
				);
			}
			System.out.println(" 共查询到 " + students.size()  + " 条记录");
		} else {
			System.out.println(" 未查询到学生信息");
		}
	}
}
