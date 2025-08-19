package com.teach.servlet;

import java.io.IOException;

import javax.servlet.ServletConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.teach.bean.User;
import com.teach.service.UserService;
import com.teach.service.implement.UserServiceImplement;

/**
 * Servlet implementation class RegistServlet
 */
@WebServlet("/RegistServlet")
public class RegistServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private ServletContext context;

	public void init(ServletConfig config) throws ServletException {
		context = config.getServletContext();
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
//		request.setCharacterEncoding("utf-8");
//		response.setContentType("text/html;utf-8");
		//获取注册的信息
		String username=request.getParameter("username");
		String email=request.getParameter("email");
		String password=request.getParameter("password");

		//创建学生对象
		//Student stu=new Student(username,email,password);
		//创建一个用户对象
		User u= new User(username,email,password);
		//通过上下文对象保存注册的信息
//		context.setAttribute(username, stu);
//		response.sendRedirect("login.html");

		/*
		 * TODO 1.首先判断用户名有没有注册
		 *      2.没有注册的用户才能存储到数据库
		 *      3，注册的用户名要返回前端提醒
		 */
		UserService uservice=new UserServiceImplement();
		String msg=uservice.regist(u);
		if(msg=="注册成功！") {
			response.sendRedirect("login.html");
		}else {
			response.getWriter().print(msg);
		}


	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
