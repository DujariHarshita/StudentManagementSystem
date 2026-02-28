package com.sms.doa.impl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.sms.dao.StudentDAO;
import com.sms.model.Student;
import com.sms.util.DBUtil;

public class PostgreSQLStudentDAO implements StudentDAO {

    @Override
    public void addStudent(Student student) {
        String sql = "INSERT INTO students (name, email, age, mobile) VALUES (?, ?, ?, ?)";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setInt(3, student.getAge());
            ps.setString(4, student.getMobile());

            ps.executeUpdate();
            System.out.println("Student Added Successfully!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT id, name, email, age, mobile FROM students";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Student s = new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getInt("age"),
                        rs.getString("mobile")
                );
                list.add(s);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public void updateEmailByMobile(String mobile, String email) {

        String sql = "UPDATE students SET email = ? WHERE mobile = ?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, mobile);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Email Updated Successfully!");
            else
                System.out.println("Mobile number not found!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteStudent(int id) {
        String sql = "DELETE FROM students WHERE id = ?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();
            if (rows > 0)
                System.out.println("Student Deleted Successfully!");
            else
                System.out.println("Student ID not found!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}