package com.teach.servlet;
import com.teach.service.StudentService;
import com.teach.service.implement.StudentServiceImplement;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class AllStuinfoServlet
 */
@WebServlet("/AllStuinfoServlet")
public class AllStuinfoServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private StudentService studentService = new StudentServiceImplement();

    /**
     * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 调用Service方法
//        List<Student> studentList = studentService.getAllStudents();
//
//        System.out.println(studentList.get(0));
//        System.out.println(studentList.get(1));
//
//        // 将学生列表存入request属性
//        request.setAttribute("studentList", studentList);
//
//        // 转发到显示学生信息的页面
//        request.getRequestDispatcher("home.html").forward(request, response);
    }

    /**
     * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
     */
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }

}