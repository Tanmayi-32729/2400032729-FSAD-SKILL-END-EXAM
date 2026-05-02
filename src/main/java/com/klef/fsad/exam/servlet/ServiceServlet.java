package com.klef.fsad.exam.servlet;

import com.klef.fsad.exam.dao.ServiceDAO;
import com.klef.fsad.exam.model.Service;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.Date;

public class ServiceServlet extends HttpServlet {
    ServiceDAO dao = new ServiceDAO();

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String action = req.getParameter("action");

        if(action.equals("insert")){
            Service s = new Service();
            s.setName(req.getParameter("name"));
            s.setStatus(req.getParameter("status"));
            s.setDate(new Date());
            dao.insert(s);
            res.getWriter().println("Inserted Successfully");
        }
        else if(action.equals("update")){
            int id = Integer.parseInt(req.getParameter("id"));
            int r = dao.update(id, req.getParameter("name"), req.getParameter("status"));
            res.getWriter().println("Updated rows: "+r);
        }
    }
}