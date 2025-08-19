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
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/StudentListServlet")
public class StudentListServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
//    private StudentService studentService = new StudentServiceImplement();// 多态：向上转型

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/json;charset=UTF-8");
//        PrintWriter out = response.getWriter();

        // TODO step1:调用Service层去获取所有学生信息

        // 方法2
        StudentService studentService = new StudentServiceImplement();
        List<Student> students = studentService.getAllStudents();

//        List<Student> studentList = studentService.getAllStudents();


        // TODO step2：将学生信息以json的格式进行返回
        Gson gson = new Gson();
        gson.toJson(students);

        // 字符串（JSON格式，字符流传输）：方便前端读取
        String json = gson.toJson(students);
        // 输出到前端
        PrintWriter out = response.getWriter();
        out.print(json);
        out.flush();


    }

//        try {
////            List<Student> studentList = studentService.getAllStudents();
//
//            // 构建JSON数组
//            StringBuilder json = new StringBuilder("[");
//            for (int i = 0; i < studentList.size(); i++) {
//                Student student = studentList.get(i);
//                json.append("{")
//                        .append("\"id\":").append(student.getId()).append(",")
//                        .append("\"name\":\"").append(escapeJson(student.getName())).append("\",")
//                        .append("\"className\":\"").append(escapeJson(student.getClassName())).append("\",")
//                        .append("\"gender\":\"").append(escapeJson(student.getGender())).append("\",")
//                        .append("\"credit\":").append(student.getCredit())
//                        .append("}");
//
//                if (i < studentList.size() - 1) {
//                    json.append(",");
//                }
//            }
//            json.append("]");
//
//            out.print(json.toString());
//        } catch (Exception e) {
//            e.printStackTrace();
//            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
//            out.print("{\"error\":\"获取学生数据失败\"}");
//        } finally {
//            out.close();
//        }
//    }
//
//    // 转义JSON特殊字符
//    private String escapeJson(String s) {
//        if (s == null) return "";
//        return s.replace("\\", "\\\\")
//                .replace("\"", "\\\"")
//                .replace("\b", "\\b")
//                .replace("\f", "\\f")
//                .replace("\n", "\\n")
//                .replace("\r", "\\r")
//                .replace("\t", "\\t");
//    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}