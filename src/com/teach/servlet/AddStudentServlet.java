package com.teach.servlet;

import java.io.BufferedReader;
import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.google.gson.Gson;
import com.teach.bean.Student;
import com.teach.service.StudentService;
import com.teach.service.implement.StudentServiceImplement;

@WebServlet("/AddStudentServlet")
public class AddStudentServlet extends HttpServlet {
	    private Gson gson = new Gson();


		@Override
	    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	        // 读取请求体里的 JSON 字符串
	        StringBuilder sb = new StringBuilder();
	        BufferedReader reader = req.getReader();
	        String line;
	        while ((line = reader.readLine()) != null) {
	            sb.append(line);
	        }
	        String json = sb.toString();


	        // 用Gson解析成Student对象
	        Student student = gson.fromJson(json, Student.class);

			//	        // 这里可以插入数据库代码，暂时用简单打印代替
//			System.out.println("接收到学生信息：");
//			System.out.println("姓名：" + student.getName());
//			System.out.println("性别：" + student.getGender());
//			System.out.println("班级：" + student.getClassName());
//			System.out.println("学分" + student.getCredit());

			StudentService stService = new StudentServiceImplement();
			stService.addStudentInfo(student);



	        // 返回简单响应
	        resp.setContentType("text/plain;charset=UTF-8");
	        resp.getWriter().write("添加成功");
	    }
}
