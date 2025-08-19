package com.teach.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.teach.bean.User;
import com.teach.utils.JDBCUtil;

public class UserDao {

    //将用户信息插入到用户表里面去
    public void saveUserInfo(User u) {
        //1.获取数据库的连接
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = JDBCUtil.getConnection();
            //2.预编译sql语句
            String sql = "insert into user (username,password,email) values (?,?,?)";
            ps = conn.prepareStatement(sql);
            //3.填充占位符
            ps.setObject(1, u.getUsername());
            ps.setObject(2, u.getPassword());
            ps.setObject(3, u.getEmail());
            //4.执行
            ps.execute();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            //5.关闭操作
            JDBCUtil.closeResource(conn, ps);
        }


    }

    //查询用户信息
    public User getUserInfo(String username) {
        //对象
        Connection conn  = null;
        //预处理对象
        PreparedStatement ps = null;
        //结果集
        ResultSet resultSet = null;
        User user=null;
        try {
            //1、取得连接
            conn = JDBCUtil.getConnection();
            //2、创建查询sql语句
            String sql  = "select id,username,password,email from user where username = ?";
            //3、通过取得的连接进行预处理sql
            ps = conn.prepareStatement(sql);
            //4、给sql语句填充值，完善sql语句
            ps.setObject(1,username);
            //5、执行，并返回结果集
            resultSet = ps.executeQuery();
            //处理结果集,判断结果集的下一条是否有数据，如果有数据就返回true并使指针下移
            if(resultSet.next()){
                int id  = resultSet.getInt(1);
                String userName  = resultSet.getString(2);
                String password  = resultSet.getString(3);
                String email = resultSet.getString(4);
                //封装到对象里
                user=new User(userName,email,password);

            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            JDBCUtil.closeResource(conn,ps);
        }
        return user;
    }

}
