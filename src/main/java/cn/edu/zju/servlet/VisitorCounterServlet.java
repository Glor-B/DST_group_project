package cn.edu.zju.servlet;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.ServletContext;
import java.io.IOException;

public class VisitorCounterServlet extends HttpServlet {

    @Override
    protected synchronized void doGet(HttpServletRequest request,
                                      HttpServletResponse response)
            throws ServletException, IOException {

        ServletContext context = getServletContext();
        Integer count = (Integer) context.getAttribute("count");

        if (count == null) {
            count = 0;
        }
        count++;  // 每访问一次 +1

        context.setAttribute("count", count);

        request.setAttribute("count", count);

        request.getRequestDispatcher("/views/counter.jsp")
                .forward(request, response);
    }
}
