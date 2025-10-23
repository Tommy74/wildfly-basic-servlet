package org.wildfly.amq.ssl;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.logging.Logger;

/**
 * Test servlet which can be used to invoke common JMS tasks in test classes.
 */
@WebServlet("/test")
public class JmsTestServlet extends HttpServlet {

	private static final Logger LOGGER = Logger.getLogger(JmsTestServlet.class.toString());

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
		resp.setContentType("text/html");
        // Actual logic goes here.
        PrintWriter out = resp.getWriter();
        out.println("<h1>OOOOOOOOOK</h1>");
	}
}
