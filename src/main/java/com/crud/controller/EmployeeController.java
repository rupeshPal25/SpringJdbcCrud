package com.crud.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.crud.config.AppConfig;
import com.crud.dao.EmployeeDao;
import com.crud.model.Employee;

@WebServlet("/")
public class EmployeeController extends HttpServlet {

    private EmployeeDao dao;

    @Override
    public void init() {

        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        dao = context.getBean(EmployeeDao.class);
    }

    @Override
    protected void doGet(
            HttpServletRequest req,
            HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");

        if(action == null) {
            listEmployee(req, resp);
        }

        else {

            switch(action) {

            case "new":
            	req.getRequestDispatcher("/WEB-INF/views/addEmployee.jsp")
            	.forward(req, resp);
                break;

            case "insert":
                insertEmployee(req, resp);
                break;

            case "edit":
                editEmployee(req, resp);
                break;

            case "update":
                updateEmployee(req, resp);
                break;

            case "delete":
                deleteEmployee(req, resp);
                break;

            default:
                listEmployee(req, resp);
                break;
            }
        }
    }

    private void insertEmployee(
            HttpServletRequest req,
            HttpServletResponse resp)
            throws IOException {

        Employee e = new Employee();

        e.setName(req.getParameter("name"));
        e.setEmail(req.getParameter("email"));
        e.setSalary(
                Double.parseDouble(
                        req.getParameter("salary")));

        dao.save(e);

        resp.sendRedirect("?");
    }

    private void listEmployee(
            HttpServletRequest req,
            HttpServletResponse resp)
            throws ServletException, IOException {

        List<Employee> list =
                dao.getAllEmployees();

        req.setAttribute("list", list);

        req.getRequestDispatcher("/WEB-INF/views/index.jsp")
        .forward(req, resp);
    }

    private void deleteEmployee(
            HttpServletRequest req,
            HttpServletResponse resp)
            throws IOException {

        int id =
                Integer.parseInt(
                        req.getParameter("id"));

        dao.delete(id);

        resp.sendRedirect("?");
    }

    private void editEmployee(
            HttpServletRequest req,
            HttpServletResponse resp)
            throws ServletException, IOException {

        int id =
                Integer.parseInt(
                        req.getParameter("id"));

        Employee emp =
                dao.getEmployeeById(id);

        req.setAttribute("emp", emp);

        req.getRequestDispatcher("/WEB-INF/views/updateEmployee.jsp")
        .forward(req, resp);
    }

    private void updateEmployee(
            HttpServletRequest req,
            HttpServletResponse resp)
            throws IOException {

        Employee e = new Employee();

        e.setId(
                Integer.parseInt(
                        req.getParameter("id")));

        e.setName(req.getParameter("name"));
        e.setEmail(req.getParameter("email"));

        e.setSalary(
                Double.parseDouble(
                        req.getParameter("salary")));

        dao.update(e);

        resp.sendRedirect("?");
    }
}