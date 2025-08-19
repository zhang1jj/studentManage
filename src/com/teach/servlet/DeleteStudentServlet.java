package com.teach.servlet;

import com.google.gson.Gson;
import com.teach.bean.Student;
import com.teach.service.StudentService;
import com.teach.service.implement.StudentServiceImplement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.IOException;

@WebServlet("/DeleteStudentServlet")
public class DeleteStudentServlet  extends HttpServlet {
    private Gson gson = new Gson();


    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        // TODO
        // 获取前端传过来的id
        String id = req.getParameter("id");

        // 调用service
        StudentService stService = new StudentServiceImplement();
        stService.removeStuByid(id);
        // 返回成功信息
        if (id == null || id.isEmpty()) {
            resp.getWriter().write("删除失败：缺少学生ID");
            return;
        }

        resp.setContentType("text/plain;charset=UTF-8");
        resp.getWriter().write("删除成功");
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }
}
