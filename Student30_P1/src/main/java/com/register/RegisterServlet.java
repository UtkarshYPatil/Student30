package com.register;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String rollNo = request.getParameter("rollNo");
        String name = request.getParameter("name");
        String course = request.getParameter("course");
        String semester = request.getParameter("semester");
        String city = request.getParameter("city");

        String error = null;
        if (isEmpty(rollNo) || isEmpty(name) || isEmpty(course) || isEmpty(semester) || isEmpty(city)) {
            error = "All fields are required.";
        }

        // request attributes live only for this request; the JSP reads them with ${...}
        request.setAttribute("rollNo", rollNo);
        request.setAttribute("name", name);
        request.setAttribute("course", course);
        request.setAttribute("semester", semester);
        request.setAttribute("city", city);

        if (error != null) {
            request.setAttribute("error", error);
            request.getRequestDispatcher("register.jsp").forward(request, response);
        } else {
            request.getRequestDispatcher("result.jsp").forward(request, response);
        }
    }

    private boolean isEmpty(String s) {
        return s == null || s.isBlank();
    }
}
