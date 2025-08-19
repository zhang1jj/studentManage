package com.teach.servlet;

import java.io.IOException;

import javax.servlet.ServletConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.teach.bean.User;
import com.teach.service.UserService;
import com.teach.service.implement.UserServiceImplement;

/**
 * Servlet implementation class LoginServlet
 */
@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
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
//		response.setContentType("text/html;charset=utf-8");
		//1、获取登录账号与密码信息
		String username=request.getParameter("username");
		String password=request.getParameter("password");

		//2.通过ServletContext context 获取注册的stu对象验证账号密码
		/*
		Student stu=(Student) context.getAttribute(username);
		if(stu!=null) {
			if(stu.getUsername().equals(username)&& stu.getPassword().equals(password)) {
				//3.创建session
				 HttpSession session = request.getSession();
		         session.setAttribute("user", username);
		         session.setMaxInactiveInterval(200);//设置session的时间
		         Cookie userCookie = new Cookie("username", username);
		         userCookie.setMaxAge(1 * 60);
		         response.addCookie(userCookie);
		       //4.跳转到首页
		         response.sendRedirect("home.html"); // 登录成功跳转首页
		         response.getWriter().print("你好！");
//		         include与forward属于请求的转发，即一个请求由多个servlet进行协同处理
//		         request.getRequestDispatcher("/HelloWordServlet").include(request, response);
//		         request.getRequestDispatcher("/HelloWordServlet").forward(request, response);
		    } else {
		        response.getWriter().println("登录失败，请检查用户名或密码！");
		    }
		}else {
			response.getWriter().println("登录失败，请检查用户名或密码！");
		}


}

		*/
		try {
//			String username = request.getParameter("username");
//			String password = request.getParameter("password");

			if (username == null || password == null || username.isEmpty()  || password.isEmpty())  {
				response.sendError(HttpServletResponse.SC_BAD_REQUEST,  "用户名或密码不能为空");
				return;
			}

			UserService uservice = new UserServiceImplement();
			User u = new User(username, "", password);
			if (uservice.login(u))  {
				HttpSession session = request.getSession();
				session.setAttribute("user",  username);
				session.setMaxInactiveInterval(200);

				Cookie userCookie = new Cookie("username", username);
				userCookie.setMaxAge(60);
				response.addCookie(userCookie);

				// 确保路径正确并终止执行
//				response.sendRedirect(request.getContextPath()  + "/home.html");
				response.sendRedirect("index.html"); // 登录成功跳转首页
//				return;
			} else {
				response.setContentType("text/html;charset=utf-8");
				response.getWriter().println(" 登录失败，请检查用户名或密码！");
			}
		} catch (Exception e) {
			response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR,  "服务器内部错误");
			e.printStackTrace();  // 输出异常日志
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
