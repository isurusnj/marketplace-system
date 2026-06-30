package com.isuru;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

//@WebServlet("/hello")
public class HelloServlet extends HttpServlet{


    /*public void service(HttpServletRequest req, HttpServletResponse res){
        System.out.println("hello is called");
    }

     */

    public void service(HttpServletRequest req, HttpServletResponse res) throws IOException {
        System.out.println("service one called");

        PrintWriter out = res.getWriter();

        res.setContentType("text/html");

        out.println("<h1><b>hello world</b></h1>");
    }
}
