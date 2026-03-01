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
@WebServlet("/Password")
public class Password extends HttpServlet{
@Override
protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	String password = req.getParameter("pass");
	HttpSession session = req.getSession();
	String mail = (String) session.getAttribute("email");
	PrintWriter pw = resp.getWriter();
	if (mail!=null) {
	String url = "jdbc:mysql://localhost:3306/tejm32?user=root&password=12345";
	String query = "select * from details where PASSWORD=?";
	
	try {
		Class.forName("com.mysql.jdbc.Driver");
		Connection connection = DriverManager.getConnection(url);
		PreparedStatement ps = connection.prepareStatement(query);
		ps.setString(1, password);
		ResultSet res = ps.executeQuery();
		if (res.next()) {
			pw.println("Your Mail : "+mail);
		} else {
			RequestDispatcher rd = req.getRequestDispatcher("Password.html");
			rd.include(req, resp);
			//pw.println("Incorrect Password");
		}
	} catch (Exception e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	} else {
		pw.println("<h1 style=color:red;><center><em>Session Expired</em></center></h1>");
	}
}
}
