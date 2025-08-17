package org.example.servlet;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import org.example.app.AppContext;
import org.example.service.DriverService;

public class DriverServlet extends HttpServlet {
    private DriverService driverService;
    public void init(ServletConfig config) throws ServletException {
        driverService= AppContext.getInstance().getBean("driverService",DriverService.class);
    }
}
