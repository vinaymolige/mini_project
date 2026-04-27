package com.miniproject.sms.servlet;

import com.miniproject.sms.util.HtmlUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class HomeServlet extends BaseServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html; charset=UTF-8");

        String body = """
                <h2>Home Page</h2>
                <p>This is a beginner-friendly DBMS mini project using Java Servlets, JDBC and H2 database.</p>
                <div class='button-group'>
                    <a class='btn' href='/students/add'>Add Student</a>
                    <a class='btn secondary' href='/students'>View Students</a>
                </div>
                """;

        response.getWriter().write(HtmlUtil.page("Home", body));
    }
}
