package com.teach.service.implement;

import com.teach.bean.Student;
import com.teach.dao.StudentDao;
import com.teach.service.StudentService;

import java.util.List;

public class StudentServiceImplement implements StudentService {

    @Override
    public List<Student> getAllStudents() {
        // TODO 调用DAO层查询用户所有信息
        // 创建studentDao类
        StudentDao studentDao = new StudentDao();

        return studentDao.selectAllSudentInfo();
    }

    @Override
    public void addStudentInfo(Student stu) {
        // TODO Auto-generated method stub
        StudentDao st=new StudentDao();
        st.insertStudentInfo(stu);
    }

    @Override
    public void removeStuByid(String stuId) {
        // TODO Auto-generated method stub
        StudentDao st=new StudentDao();
        if(!stuId.equals("undefined")) {
            st.deleteStuByid(Integer.parseInt(stuId));
        }
    }

    @Override
    public void uptstuByid(Student stu) {
        // TODO Auto-generated method stub
        StudentDao st=new StudentDao();
        if(stu!=null) {
            st.updateStuByid(stu);
        }
    }


}
