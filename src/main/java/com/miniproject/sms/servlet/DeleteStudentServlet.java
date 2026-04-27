package com.miniproject.sms.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class DeleteStudentServlet extends BaseServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idText = safeParam(request.getParameter("id"));

        try {
            int id = Integer.parseInt(idText);
            getStudentService().deleteStudent(id);
            response.sendRedirect("/students?message=Student+deleted+successfully");
        } catch (NumberFormatException e) {
            response.sendRedirect("/students?message=Invalid+student+id");
        }
    }
}
