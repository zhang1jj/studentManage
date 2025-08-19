package com.teach.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Servlet implementation class HomeServlet
 */
@WebServlet("/HomeServlet")
public class HomeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
//	    response.setContentType("text/html;charset=UTF-8");
//	    进入home页面，必须登录验证成功，取得session会话才能进入
		HttpSession session = request.getSession(false); // 不创建新 Session
		if (session==null || session.getAttribute("user") == null) {
			response.sendRedirect("login.html"); // 未登录，跳转到登录页
		}else {
			String username = (String) session.getAttribute("user");
			response.setContentType("text/html;charset=UTF-8");
//		        response.getWriter().println("<h2>欢迎 " + username + " 来到学生之家</h2>");
//		        response.getWriter().println("<a href='logout'>登出</a>");
			response.sendRedirect("home.html");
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
