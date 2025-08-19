package com.teach.service.implement;

import com.teach.bean.User;
import com.teach.dao.UserDao;
import com.teach.service.UserService;


public class UserServiceImplement implements UserService {

    @Override
    public boolean login(User u) {
        // 接下来调用dao层进行信息的验证
        UserDao ud = new UserDao();
        User us = ud.getUserInfo(u.getUsername());
        //System.out.println("查找的用户信息："+us.toString());
        //System.out.println("登录的用户信息："+u.toString());
        // 判断登录信息
        // equals比较二个字符串内容是否一样      == 比较
        if (us != null && us.getPassword().equals(u.getPassword())){
            return true;
        }else {
            return false;
        }
    }

    @Override
    /*
     * TODO 1.首先判断用户名有没有注册
     * 		2.没有注册的用户才能存储到数据库
     * 		3.注册的用户名要返回前端提醒
     */
    public String regist(User u){
        // 通过用户名去查询有没有注册
        UserDao ud = new UserDao();
        User us = ud.getUserInfo(u.getUsername());
        if (us == null){
            // 把用户存储到数据库中
            ud.saveUserInfo(u);
            return "OK,注册成功";
        }else {
            return "用户名已注册!!!";
        }
    }


}
