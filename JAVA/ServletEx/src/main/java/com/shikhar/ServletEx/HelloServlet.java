package com.shikhar.ServletEx;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class HelloServlet extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException{
        System.out.println("In Service");
        resp.setContentType("text/html");

        PrintWriter result=resp.getWriter();
        result.println("<h4><b>Hello World in Servlet</b></h4>");
    }
}
