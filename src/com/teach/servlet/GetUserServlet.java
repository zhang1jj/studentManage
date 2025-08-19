package com.teach.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Servlet implementation class GetUserServlet
 */
@WebServlet("/GetUserServlet")
public class GetUserServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 设置编码
        request.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");

        // 获取 session
        HttpSession session = request.getSession(false);
        String username = "未登录";

        // 获取登录用户
        if (session != null) {
            Object user = session.getAttribute("user");
            if (user != null) {
                if (user instanceof String) {
                    username = (String) user;
                } else if (user instanceof com.teach.bean.User) {
                    username = ((com.teach.bean.User) user).getUsername();
                }
            }
        }

        // 返回 JSON 数据
        response.getWriter().write("{\"username\": \"" + username + "\"}");
    }
}