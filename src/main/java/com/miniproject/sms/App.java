package com.miniproject.sms;

import com.miniproject.sms.dao.StudentDao;
import com.miniproject.sms.service.StudentService;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.net.URL;

public class App {
    public static void main(String[] args) throws Exception {
        int port = 8080;
        StudentService studentService = new StudentService(new StudentDao());
        studentService.seedData();

        startJettyServer(port, studentService);
    }

    private static void startJettyServer(int port, StudentService studentService) throws Exception {
        try {
            Class<?> serverClass = Class.forName("org.eclipse.jetty.server.Server");
            Class<?> contextClass = Class.forName("org.eclipse.jetty.servlet.ServletContextHandler");
            Class<?> holderClass = Class.forName("org.eclipse.jetty.servlet.ServletHolder");
            Class<?> defaultServletClass = Class.forName("org.eclipse.jetty.servlet.DefaultServlet");

            Object server = serverClass.getConstructor(int.class).newInstance(port);
            int sessionsConst = contextClass.getField("SESSIONS").getInt(null);
            Object context = contextClass.getConstructor(int.class).newInstance(sessionsConst);

            invoke(contextClass, context, "setContextPath", new Class[]{String.class}, "/");
            invoke(contextClass, context, "setAttribute", new Class[]{String.class, Object.class}, "studentService", studentService);

            Class<?> homeServlet = Class.forName("com.miniproject.sms.servlet.HomeServlet");
            Class<?> addServlet = Class.forName("com.miniproject.sms.servlet.AddStudentServlet");
            Class<?> viewServlet = Class.forName("com.miniproject.sms.servlet.ViewStudentsServlet");
            Class<?> deleteServlet = Class.forName("com.miniproject.sms.servlet.DeleteStudentServlet");
            Class<?> editServlet = Class.forName("com.miniproject.sms.servlet.EditStudentServlet");

            invoke(contextClass, context, "addServlet", new Class[]{Class.class, String.class}, homeServlet, "/");
            invoke(contextClass, context, "addServlet", new Class[]{Class.class, String.class}, addServlet, "/students/add");
            invoke(contextClass, context, "addServlet", new Class[]{Class.class, String.class}, viewServlet, "/students");
            invoke(contextClass, context, "addServlet", new Class[]{Class.class, String.class}, deleteServlet, "/students/delete");
            invoke(contextClass, context, "addServlet", new Class[]{Class.class, String.class}, editServlet, "/students/edit");

            URL staticUrl = App.class.getClassLoader().getResource("static");
            if (staticUrl != null) {
                Constructor<?> holderCtor = holderClass.getConstructor(String.class, Class.class);
                Object defaultServlet = holderCtor.newInstance("static", defaultServletClass);
                invoke(holderClass, defaultServlet, "setInitParameter", new Class[]{String.class, String.class}, "resourceBase", staticUrl.toExternalForm());
                invoke(holderClass, defaultServlet, "setInitParameter", new Class[]{String.class, String.class}, "pathInfoOnly", "true");
                invoke(holderClass, defaultServlet, "setInitParameter", new Class[]{String.class, String.class}, "dirAllowed", "false");
                invoke(contextClass, context, "addServlet", new Class[]{holderClass, String.class}, defaultServlet, "/static/*");
            }

            Class<?> handlerClass = Class.forName("org.eclipse.jetty.server.Handler");
            invoke(serverClass, server, "setHandler", new Class[]{handlerClass}, context);
            invoke(serverClass, server, "start", new Class[]{});
            System.out.println("Server started at http://localhost:" + port);
            invoke(serverClass, server, "join", new Class[]{});
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException(
                    "Jetty/Servlet dependencies are not available. Load Maven dependencies and try again.",
                    e
            );
        }
    }

    private static void invoke(Class<?> type, Object target, String method, Class<?>[] params, Object... args) throws Exception {
        Method m = type.getMethod(method, params);
        m.invoke(target, args);
    }
}
