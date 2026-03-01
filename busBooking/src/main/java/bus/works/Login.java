package bus.works;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
@WebServlet("/Login")
public class Login extends HttpServlet{
@Override
protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

	String mail = req.getParameter("mail");
	String pass = req.getParameter("pass");
	
	HttpSession settion = req.getSession();
	String name = (String)settion.getAttribute("name");
	String email = (String)settion.getAttribute("mail");
	String password = (String)settion.getAttribute("password");
	PrintWriter pw = resp.getWriter();
	if ((mail.equals(email)) &&(pass.equals(password))) {
		pw.println("<h1 style=color:green;><center>Hi "+name+"</center></h1>");
		pw.println("<h1 style=color:green;><center>Welcome To SRINIVAS WORLD </center></h1>");
		pw.println("<h1 style=color:green;><center>Your Email id : "+email+"</center></h1>");
		pw.println("<h1 style=color:green;><center>♥ Thank You For Visiting ♥</center></h1>");
	} else {
		RequestDispatcher rd = req.getRequestDispatcher("Login.html");
		rd.include(req, resp);
	}
}
}
