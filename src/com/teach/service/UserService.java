package com.teach.service;

import com.teach.bean.User;

/**
 * 接口里面的全是抽象方法与常量
 * 方法中的public abstract 可省略
 * 接口需要通过实现类进行使用,实现类UserServiceImplement必须重写接口中所有方法
 */

// 业务接口   对应的是模块功能
public interface UserService {


    // 登录功能
    boolean login(User u);

    // 注册功能
    String regist(User u);


}
