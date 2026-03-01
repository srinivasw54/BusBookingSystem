package bus.works;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
@WebServlet("/Email")
public class Email extends HttpServlet{
protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	String mail = req.getParameter("mail");
	HttpSession session = req.getSession();
	
	String url = "jdbc:mysql://localhost:3306/tejm32?user=root&password=12345";
	String query = "select * from details where MAIL=?";
	
	try {
		Class.forName("com.mysql.jdbc.Driver");
		Connection connection = DriverManager.getConnection(url);
		PreparedStatement ps = connection.prepareStatement(query);
		ps.setString(1, mail);
		ResultSet res = ps.executeQuery();
		System.out.println("exe");
		if (res.next()) {
			System.out.println("res got");
			session.setAttribute("email", mail);
			session.setMaxInactiveInterval(10);
			RequestDispatcher rd = req.getRequestDispatcher("Password.html");
			rd.forward(req, resp);
		} else {
			RequestDispatcher rd = req.getRequestDispatcher("Email.html");
			rd.include(req, resp);
		}
	} catch (Exception e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}
}
