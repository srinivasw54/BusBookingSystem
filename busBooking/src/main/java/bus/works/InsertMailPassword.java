package bus.works;

import java.io.IOException;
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
@WebServlet("/InsertMailPassword")
public class InsertMailPassword extends HttpServlet{

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String mail = req.getParameter("mail");
		String pass = req.getParameter("pass");
		
		HttpSession session = req.getSession();
		String url = "jdbc:mysql://localhost:3306/tejm32?user=root&password=12345";
		String insert = "insert into details (MAIL,PASSWORD)values(?,?)";
		
		try {
			Class.forName("com.mysql.jdbc.Driver");
			Connection connection = DriverManager.getConnection(url);
			PreparedStatement ps = connection.prepareStatement(insert);
			ps.setString(1, mail);
			ps.setString(2, pass);
			int num = ps.executeUpdate();
			if (num!=0) {
					session.setMaxInactiveInterval(20);
					session.setAttribute("mail", mail);
					session.setAttribute("pass", pass);
					RequestDispatcher rd = req.getRequestDispatcher("UpdateDetails.html");
					rd.forward(req, resp);
			} else {
				RequestDispatcher rd = req.getRequestDispatcher("InsertMailPassword.html");
				rd.include(req, resp);

			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
