package com.miniproject.sms.servlet;

import com.miniproject.sms.util.HtmlUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class AddStudentServlet extends BaseServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html; charset=UTF-8");

        String error = safeParam(request.getParameter("error"));
        String messageBlock = error.isEmpty() ? "" : "<p class='error'>" + HtmlUtil.escape(error) + "</p>";

        String body = messageBlock + """
                <h2>Add Student</h2>
                <form method='post' action='/students/add'>
                    <label>Name:</label>
                    <input type='text' name='name' required>

                    <label>Age:</label>
                    <input type='number' name='age' min='1' required>

                    <label>Course:</label>
                    <input type='text' name='course' required>

                    <button type='submit'>Save Student</button>
                </form>
                """;

        response.getWriter().write(HtmlUtil.page("Add Student", body));
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String name = safeParam(request.getParameter("name"));
        String course = safeParam(request.getParameter("course"));
        int age = parseAge(safeParam(request.getParameter("age")));

        if (name.isEmpty() || course.isEmpty() || age <= 0) {
            response.sendRedirect("/students/add?error=Please+enter+valid+student+details");
            return;
        }

        getStudentService().addStudent(name, age, course);
        response.sendRedirect("/students?message=Student+added+successfully");
    }
}
