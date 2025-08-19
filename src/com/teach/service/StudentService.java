package com.teach.service;

import java.util.List;

import com.teach.bean.Student;

public interface StudentService {

    // 获取所有学生信息
    List<Student> getAllStudents();

    //添加学生信息
    void addStudentInfo(Student stu);

    //删除学生信息
    void removeStuByid(String id);

    //编辑学生信息
    void uptstuByid(Student stu);
}
