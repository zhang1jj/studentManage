package com.teach.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.teach.bean.Student;
import com.teach.utils.JDBCUtil;

public class StudentDao {

    // TODO 查询所有的学生信息 返回 List<Student>
    public List<Student> selectAllSudentInfo() {
        List<Student> stuList=new ArrayList<>();
        //TODO 查询数据库中的所有学生信息
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet set=null;
        try {
            conn = JDBCUtil.getConnection();
            String sql = "select * from student";
            ps = conn.prepareStatement(sql);
            set = ps.executeQuery();
            while(set.next()) {
                stuList.add(new Student(set.getInt("id"),set.getString("name"),set.getString("className"),set.getString("gender"),set.getFloat("credit")));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            JDBCUtil.closeResource(conn, ps);
        }

        return stuList;
    }

    //数据库添加学生信息
    public void insertStudentInfo(Student stu) {
        //TODO 查询数据库中的所有学生信息
        Connection conn  = null;
        //预处理对象
        PreparedStatement ps = null;
        try {
            conn = JDBCUtil.getConnection();
            //2.预编译sql语句
            String sql = "insert into student (name,class,gender,credit) values (?,?,?,?)";
            ps = conn.prepareStatement(sql);
            //3.填充占位符
            ps.setObject(1, stu.getName());
            ps.setObject(2, stu.getClassName());
            ps.setObject(3, stu.getGender());
            ps.setObject(4, stu.getCredit());
            //4.执行
            ps.execute();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            //5.关闭操作
            JDBCUtil.closeResource(conn, ps);
        }
    }

    //删除学生信息

    public void deleteStuByid(int id) {
        Connection conn  = null;
        //预处理对象
        PreparedStatement ps = null;
        try {
            conn = JDBCUtil.getConnection();
            //2.预编译sql语句
            String sql = " delete from student where id=?";
            ps = conn.prepareStatement(sql);
            //3.填充占位符
            ps.setObject(1, id);

            //4.执行
            ps.execute();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            //5.关闭操作
            JDBCUtil.closeResource(conn, ps);
        }
    }

    //编辑学生信息
    public void updateStuByid(Student stu) {
        System.out.println("学生信息："+stu);
        //TODO 查询数据库中的所有学生信息
        Connection conn  = null;
        //预处理对象
        PreparedStatement ps = null;
        try {
            conn = JDBCUtil.getConnection();
            //2.预编译sql语句
            String sql = "UPDATE student  SET name = ?, gender = ?, class = ?, credit = ? WHERE id = ?";
            ps = conn.prepareStatement(sql);
            //3.填充占位符
            ps.setObject(1, stu.getName());
            ps.setObject(2, stu.getGender());
            ps.setObject(3, stu.getClassName());
            ps.setObject(4, stu.getCredit());
            ps.setObject(5, stu.getId());
            //4.执行
            ps.execute();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            //5.关闭操作
            JDBCUtil.closeResource(conn, ps);
        }
    }

//        List<Student> stuList = new ArrayList<>();
//        //对象
//        Connection conn  = null;
//        //处理对象
//        Statement stmt = null;
//        //结果集
//        ResultSet rs = null;
//
//        try {
//            conn = JDBCUtil.getConnection();
//
//            // 执行SQL查询
//            String sql = "SELECT * FROM student";
//            rs = stmt.executeQuery(sql);
//
//            // 处理查询结果
//            while (rs.next()) {
//                int id = rs.getInt("id");
//                String name = rs.getString("name");
//                String className = rs.getString("class");
//                String gender = rs.getString("gender");
//                float credit = rs.getFloat("credit");
//
//                // 创建Student对象并添加到列表
//                Student student = new Student(id, name, className, gender, credit);
//                stuList.add(student);
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        } catch (Exception e) {
//            e.printStackTrace();
//        } finally {
//            // 关闭资源
//            try {
//                if (rs != null) rs.close();
//                if (stmt != null) stmt.close();
//                if (conn != null) conn.close();
//            } catch (SQLException e) {
//                e.printStackTrace();
//            }
//        }
//
//        return stuList;
//    }

}