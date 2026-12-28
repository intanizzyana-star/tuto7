package com.student.controller;

import com.student.dao.StudentDAO;
import com.student.model.Student;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/students")
public class StudentServlet extends HttpServlet {

    private final StudentDAO studentDAO = new StudentDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("new".equals(action)) {
            RequestDispatcher dispatcher = request.getRequestDispatcher("add-student.jsp");
            dispatcher.forward(request, response);
            return;
        }

        try {
            List<Student> listStudents = studentDAO.getAllStudents();
            request.setAttribute("studentList", listStudents);
            RequestDispatcher dispatcher = request.getRequestDispatcher("list-students.jsp");
            dispatcher.forward(request, response);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        Student newStudent = new Student();
        newStudent.setMatricNo(request.getParameter("matricNo"));
        newStudent.setName(request.getParameter("name"));
        newStudent.setEmail(request.getParameter("email"));
        newStudent.setProgram(request.getParameter("program"));

        try {
            studentDAO.addStudent(newStudent);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
        response.sendRedirect("students");
    }
}