package com.miniproject.sms.servlet;

import com.miniproject.sms.model.Student;
import com.miniproject.sms.util.HtmlUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

public class ViewStudentsServlet extends BaseServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html; charset=UTF-8");

        String message = safeParam(request.getParameter("message"));
        StringBuilder rows = new StringBuilder();
        List<Student> students = getStudentService().getAllStudents();

        if (students.isEmpty()) {
            rows.append("<tr><td colspan='5'>No students found. Add your first student.</td></tr>");
        } else {
            for (Student student : students) {
                rows.append("<tr>")
                        .append("<td>").append(student.getId()).append("</td>")
                        .append("<td>").append(HtmlUtil.escape(student.getName())).append("</td>")
                        .append("<td>").append(student.getAge()).append("</td>")
                        .append("<td>").append(HtmlUtil.escape(student.getCourse())).append("</td>")
                        .append("<td>")
                        .append("<a class='small-link' href='/students/edit?id=").append(student.getId()).append("'>Edit</a>")
                        .append("<form class='inline-form' method='post' action='/students/delete'>")
                        .append("<input type='hidden' name='id' value='").append(student.getId()).append("'>")
                        .append("<button class='danger' type='submit'>Delete</button>")
                        .append("</form>")
                        .append("</td>")
                        .append("</tr>");
            }
        }

        String messageBlock = message.isEmpty() ? "" : "<p class='success'>" + HtmlUtil.escape(message) + "</p>";
        String body = messageBlock + """
                <h2>View Students</h2>
                <table>
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Name</th>
                            <th>Age</th>
                            <th>Course</th>
                            <th>Action</th>
                        </tr>
                    </thead>
                    <tbody>
                """ + rows + """
                    </tbody>
                </table>
                """;

        response.getWriter().write(HtmlUtil.page("View Students", body));
    }
}
