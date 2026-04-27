package com.miniproject.sms.util;

public final class HtmlUtil {
    private HtmlUtil() {
    }

    public static String escape(String value) {
        if (value == null) {
            return "";
        }
        return value
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }

    public static String page(String title, String content) {
        return "<!DOCTYPE html>"
                + "<html><head><meta charset='UTF-8'>"
                + "<meta name='viewport' content='width=device-width, initial-scale=1.0'>"
                + "<title>" + escape(title) + "</title>"
                + "<link rel='stylesheet' href='/static/style.css'>"
                + "</head><body>"
                + "<div class='container'>"
                + "<h1>Student Management System</h1>"
                + "<nav><a href='/'>Home</a> | <a href='/students/add'>Add Student</a> | <a href='/students'>View Students</a></nav>"
                + "<hr>"
                + content
                + "</div>"
                + "</body></html>";
    }
}

