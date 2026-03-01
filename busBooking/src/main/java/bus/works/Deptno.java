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
@WebServlet("/Deptno")
public class Deptno extends HttpServlet{

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String dept=req.getParameter("dept");
		int deptno = Integer.valueOf(dept);
		HttpSession session = req.getSession();
		
		String url = "jdbc:mysql://localhost:3306/tejm32?user=root&password=12345";
		String query = "select * from employee where deptno=?";
		
		try {
			Class.forName("com.mysql.jdbc.Driver");
			Connection connection = DriverManager.getConnection(url);
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setInt(1,deptno);
			ResultSet res = ps.executeQuery();
			if (res.next()) {
				session.setAttribute("deptno", deptno);
				session.setMaxInactiveInterval(10);
				RequestDispatcher rd = req.getRequestDispatcher("UpdateName.html");
				rd.forward(req, resp);
			} else {
				RequestDispatcher rd = req.getRequestDispatcher("Deptno.html");
				rd.include(req, resp);
				
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
