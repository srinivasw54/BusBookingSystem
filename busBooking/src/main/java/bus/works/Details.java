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
@WebServlet("/Details")
public class Details extends HttpServlet{

	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String name = req.getParameter("name");
		String mail = req.getParameter("mail");
		String pass = req.getParameter("pass");
		String mobile = req.getParameter("mobile");
		HttpSession session = req.getSession();

		String url = "jdbc:mysql://localhost:3306/tejm32?user=root&password=12345";
		String query = "insert into details(NAME,MAIL,PASSWORD,MOBILE)values(?,?,?,?)";
		
		
			try {
				Class.forName("com.mysql.jdbc.Driver");
				Connection connection = DriverManager.getConnection(url);
				PreparedStatement ps = connection.prepareStatement(query);
				ps.setString(1, name);
				ps.setString(2, mail);
				ps.setString(3, pass);
				ps.setString(4, mobile);
				int num = ps.executeUpdate();
				if (num!=0) {
					session.setAttribute("name", name);
					session.setAttribute("mail", mail);
					session.setAttribute("password", pass);
					session.setAttribute("mobile", mobile);
					RequestDispatcher rd = req.getRequestDispatcher("Login.html");
					rd.forward(req, resp);
				} else {
					RequestDispatcher rd = req.getRequestDispatcher("Details.html");
					rd.include(req, resp);

				}
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	}
}
