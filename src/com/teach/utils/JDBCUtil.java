package com.teach.utils;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;
/**
 * @Description 数据连接工具
 * @Author Hopo
 * @Date $ $
 */
public class JDBCUtil {
    //mysql用户名
    public static String user="root";
    //mysql密码
    public static String psw="m123";
    //连接url地址  test是连接的数据库名称
    public static String url="jdbc:mysql://127.0.0.1:3306/stu_manager?serverTimezone=GMT%2B8&useUnicode=true&characterEncoding=utf-8&useSSL=false";
    //加载驱动的名称  注意如果不是mysql8.0以上版本 名称为：com.mysql.jdbc.Driver
    public static String driverName="com.mysql.cj.jdbc.Driver";
   
    //取得连接
    public static Connection getConnection() throws Exception {
       //加载驱动
        Class.forName(driverName);//加载驱动包
        //获取链接
        Connection conn = DriverManager.getConnection(url, user, psw);
        return conn;
    }

    //关闭数据连接 conn连接对象  ps操作对象
    public static void  closeResource(Connection conn, Statement ps) {
        try {
            if (ps != null)
                ps.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        try {
            if (conn != null)
                conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }	
}