package com.student.dao;

import com.student.model.Student;
import com.student.util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    public List<Student> getAllStudents() throws SQLException {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT id, matric_no, name, email, program FROM students ORDER BY id DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Student s = new Student();
                s.setId(rs.getInt("id"));
                s.setMatricNo(rs.getString("matric_no"));
                s.setName(rs.getString("name"));
                s.setEmail(rs.getString("email"));
                s.setProgram(rs.getString("program"));
                list.add(s);
            }
        }
        return list;
    }

    public void addStudent(Student student) throws SQLException {
        String sql = "INSERT INTO students (matric_no, name, email, program) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, student.getMatricNo());
            stmt.setString(2, student.getName());
            stmt.setString(3, student.getEmail());
            stmt.setString(4, student.getProgram());
            stmt.executeUpdate();
        }
    }
}