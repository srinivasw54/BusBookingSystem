package bus.works;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
@WebServlet("/MailPasswordTo")
public class MailPasswordTo extends HttpServlet{
@Override
protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

	String mail = req.getParameter("mail");
	String pass = req.getParameter("pass");
	
	HttpSession session = req.getSession();
	String url = "jdbc:mysql://localhost:3306/tejm32?user=root&password=12345";
	String fetch = "select * from details where MAIL=? AND PASSWORD=?";
	
	try {
		Class.forName("com.mysql.jdbc.Driver");
		Connection connection = DriverManager.getConnection(url);
		PreparedStatement ps = connection.prepareStatement(fetch);
		ps.setString(1, mail);
		ps.setString(2, pass);
		ResultSet res = ps.executeQuery();
		PrintWriter pw = resp.getWriter();
		if (res.next()) {
			pw.println("<h1 style=color:green;><center>Ur Id : "+res.getInt(1)+"</center></h1>");
			pw.println("<h1 style=color:green;><center>Ur Name : "+res.getString(2)+"</center></h1>");
			pw.println("<h1 style=color:green;><center>Ur mail : "+res.getString(3)+"</center></h1>");
			pw.println("<h1 style=color:green;><center>Ur Address : "+res.getString(5)+"</center></h1>");
		} else {
			RequestDispatcher rd = req.getRequestDispatcher("LoginTo.html");
			rd.include(req, resp);
		}
	}catch (Exception e) {
		// TODO: handle exception
		e.printStackTrace();
	}
}
}
