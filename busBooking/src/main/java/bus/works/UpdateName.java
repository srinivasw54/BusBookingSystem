package bus.works;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
@WebServlet("/UpdateName")
public class UpdateName extends HttpServlet{
@Override
protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

	String name=req.getParameter("name");
	String id=req.getParameter("id");
	int idno = Integer.valueOf(id);
	HttpSession session = req.getSession();
	Integer deptno = (Integer) session.getAttribute("deptno");
	PrintWriter pw = resp.getWriter();
	if (deptno!=null) {

		
		String url = "jdbc:mysql://localhost:3306/tejm32?user=root&password=12345";
		String query = "update employee set name=? where id=?";
		
		try {
			Class.forName("com.mysql.jdbc.Driver");
			Connection connection = DriverManager.getConnection(url);
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setString(1, name);
			ps.setInt(2, idno);
			int num = ps.executeUpdate();
			if (num!=0) {
				
				pw.println("<h1 style=color:green;><center>Name Updated To : "+name+"</center></h1>");
				pw.println("Updated");
			} else {
				pw.println("Not Updated");
				RequestDispatcher rd = req.getRequestDispatcher("Deptno.html");
				rd.include(req, resp);
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	} else {
		pw.println("<h1 style=color:red;><center>Session Expired</center></h1>");
	}
	
}
}
