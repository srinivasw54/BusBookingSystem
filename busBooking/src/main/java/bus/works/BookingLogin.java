package bus.works;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
@WebServlet("/BookingLogin")
public class BookingLogin extends HttpServlet{
	public static String email;
	public static String password;
protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
	String mail = req.getParameter("mail");
	String pass = req.getParameter("pass");
	email=mail;
	password = pass;
	HttpSession session = req.getSession();
	
	String url="jdbc:mysql://localhost:3306/tejm32?user=root&password=12345";
	String insert = "insert into booking (mail,password)values(?,?)";
	
	try {
		Class.forName("com.mysql.jdbc.Driver");
		Connection connection = DriverManager.getConnection(url);
		PreparedStatement ps = connection.prepareStatement(insert);
		ps.setString(1, mail);
		ps.setString(2, pass);
		int num = ps.executeUpdate();
		if (num!=0) {
			session.setAttribute("mail", mail);
			session.setAttribute("pass", pass);
			session.setMaxInactiveInterval(60);
			
			RequestDispatcher rd = req.getRequestDispatcher("BookingDetails.html");
			rd.forward(req, resp);
		} else {
			RequestDispatcher rd = req.getRequestDispatcher("BookingLogin.html");
			rd.include(req, resp);

		}
	} catch (Exception e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
}
}
