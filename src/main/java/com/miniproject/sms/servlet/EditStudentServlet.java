package com.miniproject.sms.servlet;

import com.miniproject.sms.model.Student;
import com.miniproject.sms.util.HtmlUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Optional;

public class EditStudentServlet extends BaseServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html; charset=UTF-8");
        String idText = safeParam(request.getParameter("id"));

        try {
            int id = Integer.parseInt(idText);
            Optional<Student> optionalStudent = getStudentService().getStudentById(id);
            if (optionalStudent.isEmpty()) {
                response.sendRedirect("/students?message=Student+not+found");
                return;
            }

            Student student = optionalStudent.get();
            String error = safeParam(request.getParameter("error"));
            String messageBlock = error.isEmpty() ? "" : "<p class='error'>" + HtmlUtil.escape(error) + "</p>";

            String formHtml = String.format("""
                    <h2>Edit Student</h2>
                    <form method='post' action='/students/edit'>
                        <input type='hidden' name='id' value='%d'>

                        <label>Name:</label>
                        <input type='text' name='name' required value='%s'>

                        <label>Age:</label>
                        <input type='number' name='age' min='1' required value='%d'>

                        <label>Course:</label>
                        <input type='text' name='course' required value='%s'>

                        <button type='submit'>Update Student</button>
                    </form>
                    """,
                    student.getId(),
                    HtmlUtil.escape(student.getName()),
                    student.getAge(),
                    HtmlUtil.escape(student.getCourse())
            );

            String body = messageBlock + formHtml;
            response.getWriter().write(HtmlUtil.page("Edit Student", body));
        } catch (NumberFormatException e) {
            response.sendRedirect("/students?message=Invalid+student+id");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idText = safeParam(request.getParameter("id"));
        String name = safeParam(request.getParameter("name"));
        String course = safeParam(request.getParameter("course"));
        int age = parseAge(safeParam(request.getParameter("age")));

        try {
            int id = Integer.parseInt(idText);
            if (name.isEmpty() || course.isEmpty() || age <= 0) {
                response.sendRedirect("/students/edit?id=" + id + "&error=Please+enter+valid+student+details");
                return;
            }

            getStudentService().updateStudent(id, name, age, course);
            response.sendRedirect("/students?message=Student+updated+successfully");
        } catch (NumberFormatException e) {
            response.sendRedirect("/students?message=Invalid+student+id");
        }
    }
}
