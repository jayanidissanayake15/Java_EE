import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/customer")
public class CustomerServlet extends HttpServlet {

    private final List<Customer> customerList = new ArrayList<>();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String id = req.getParameter("id");
        String name = req.getParameter("name");
        String address = req.getParameter("address");

        customerList.add(new Customer(id, name, address));
        resp.getWriter().println("Customer Saved Successfully!");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html;charset=UTF-8");

        for (Customer c : customerList) {
            resp.getWriter().println("<tr>" +
                    "<td>" + c.getId() + "</td>" +
                    "<td>" + c.getName() + "</td>" +
                    "<td>" + c.getAddress() + "</td>" +
                    "</tr>");
        }
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String id = req.getParameter("id");
        String name = req.getParameter("name");
        String address = req.getParameter("address");

        boolean updated = false;

        for (Customer c : customerList) {
            if (c.getId().equals(id)) {
                c.setName(name);
                c.setAddress(address);
                updated = true;
                break;
            }
        }

        resp.setContentType("text/plain");
        if (updated) {
            resp.getWriter().println("Customer Updated Successfully!");
        } else {
            resp.getWriter().println("Customer with ID " + id + " not found!");
        }
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String id = req.getParameter("id");

        boolean removed = customerList.removeIf(c -> c.getId().equals(id));

        resp.setContentType("text/plain");
        if (removed) {
            resp.getWriter().println("Customer Deleted Successfully!");
        } else {
            resp.getWriter().println("Customer with ID " + id + " not found!");
        }
    }
}