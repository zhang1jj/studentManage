package com.teach.filter;

import java.io.IOException;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpSession;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet Filter implementation class AuthFiter
 */
//@WebFilter("/*")
public class AuthFilter implements Filter {
	/**
	 * @see Filter#doFilter(ServletRequest, ServletResponse, FilterChain)
	 */
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {

		HttpServletRequest req = (HttpServletRequest) request;
		HttpServletResponse resp = (HttpServletResponse) response;
		//获取请求路径.
		String uri = req.getRequestURI();

		// 放行以下路径
		if (uri.endsWith("login.html") || uri.endsWith("login") || uri.endsWith("logout")  || uri.endsWith("regist.html") ||
				uri.endsWith("RegistServlet") || uri.endsWith("LoginServlet") ||
				uri.endsWith("StudentListServlet") || uri.endsWith("AllStuinfoServlet") ||
				uri.endsWith("AddStudentServlet") || uri.endsWith(".js")  ||
				uri.endsWith(".css") ||
				uri.contains("css/") || uri.contains("/js/") ||
				uri.contains("/images/") || uri.contains("/static/")) {
			chain.doFilter(request, response);
			return;
		}
		// 做登录会话验证
		HttpSession session = req.getSession(false);
		boolean loggedIn = session != null && session.getAttribute("user") != null;

		if (loggedIn) {
			chain.doFilter(request, response); // 已登录，放行
		} else {
			// 未登录，重定向到登录页面
			resp.sendRedirect("login.html");
		}
	}


	/**
	 * @see Filter#init(FilterConfig)
	 */
	public void init(FilterConfig fConfig) throws ServletException {
		// TODO Auto-generated method stub
		System.out.println("登录认证拦截");
	}

	/**
	 * @see Filter#destroy()
	 */
	public void destroy() {
		// TODO Auto-generated method stub
	}

}
