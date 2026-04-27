package com.miniproject.sms.servlet;

import com.miniproject.sms.service.StudentService;
import jakarta.servlet.http.HttpServlet;

public abstract class BaseServlet extends HttpServlet {
    private static final String STUDENT_SERVICE_KEY = "studentService";

    protected StudentService getStudentService() {
        Object service = getServletContext().getAttribute(STUDENT_SERVICE_KEY);
        if (service instanceof StudentService studentService) {
            return studentService;
        }
        throw new IllegalStateException("StudentService not found in servlet context");
    }

    protected String safeParam(String value) {
        return value == null ? "" : value.trim();
    }

    protected int parseAge(String value) {
        try {
            int age = Integer.parseInt(value);
            return age > 0 ? age : -1;
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
