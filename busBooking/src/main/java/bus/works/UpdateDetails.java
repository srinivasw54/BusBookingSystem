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
@WebServlet("/UpdateDetails")
public class UpdateDetails extends HttpServlet{
@Override
protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

	String name = req.getParameter("name");
	String mb = req.getParameter("mobile");
	String addr = req.getParameter("add");
	
	HttpSession session = req.getSession();
	PrintWriter pw = resp.getWriter();
	String mail = (String) session.getAttribute("mail");
	String pass = (String) session.getAttribute("pass");
	String email= mail;
	String password = pass;
	String url = "jdbc:mysql://localhost:3306/tejm32?user=root&password=12345";
	if (mail!=null) {
		String insert = "Update details set NAME=?,MOBILE=?,Address=? where MAIL=?";
		
		try {
			Class.forName("com.mysql.jdbc.Driver");
			Connection connection = DriverManager.getConnection(url);
			PreparedStatement ps = connection.prepareStatement(insert);
			ps.setString(1, name);
			ps.setString(2, mb);
			ps.setString(3, addr);
			ps.setString(4, mail);
			int num = ps.executeUpdate();
			if (num!=0) {
				
				pw.println("<h1 style=color:green;><center><em>Data Updated</em></center></h1>");
				RequestDispatcher rd = req.getRequestDispatcher("LoginTo.html");
				rd.forward(req, resp);
			} else {
				pw.println("<h1 style=color:red;><center><em>Data Not Updated</em></center></h1>");
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	} else {
		String fetch = "select * from details";
		String delete = "delete from details where id=?";
		try {
			Class.forName("com.mysql.jdbc.Driver");
			Connection connection = DriverManager.getConnection(url);
			PreparedStatement ps = connection.prepareStatement(fetch);
			PreparedStatement ps1 = connection.prepareStatement(delete);
			ResultSet res = ps.executeQuery();
			if (res.last()) {
				int id = res.getInt(1);
				ps1.setInt(1, id);
				int num =ps1.executeUpdate();
				if (num!=0) {
					pw.println("<h1 style=color:red;><center><em>Data Deleted Session Expired.....! </em></center></h1>");					
				} else {

					pw.println("<h1 style=color:red;><center><em>Data Not Deleted Session Expired.....! </em></center></h1>");
				}
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
}
