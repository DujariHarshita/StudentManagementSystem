package com.sms.dao;

import java.util.List;
import com.sms.model.Student;

public interface StudentDAO {

    void addStudent(Student student);

    List<Student> getAllStudents();

    void updateEmailByMobile(String mobile, String email);

    void deleteStudent(int id);
}