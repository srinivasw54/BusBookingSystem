package bus.works;

import java.beans.Statement;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/BookingDetails")
public class BookingDetails extends HttpServlet{
public static int gap = 1;
public static int gaps = 15;
public static String ap;
protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	String name = req.getParameter("name");
	String from = req.getParameter("from");
	String to = req.getParameter("to");
	String date = req.getParameter("date");
	HttpSession session = req.getSession();
	String mail = (String) session.getAttribute("mail");
	String pass = (String) session.getAttribute("pass");
	PrintWriter pw = resp.getWriter();
	
	String url="jdbc:mysql://localhost:3306/tejm32?user=root&password=12345";
	String insert = "update booking set name=?,wherefrom=?,date=?,towhere=? where mail=?";
	String fetch = "select * from booking where mail=? And password=?";
	if (mail!=null) {
	try {
		Class.forName("com.mysql.jdbc.Driver");
		Connection connection = DriverManager.getConnection(url);
		PreparedStatement ps = connection.prepareStatement(insert);
		PreparedStatement ps1 = connection.prepareStatement(fetch);
		ps.setString(1, name);
		ps.setString(2, from);
		ps.setString(3, date);
		ps.setString(4, to);
		ps.setString(5, mail);
		int num = ps.executeUpdate();
		if (num!=0) {
			ps1.setString(1, mail);
			ps1.setString(2, pass);
			ResultSet res  = ps1.executeQuery();
			if (res.next()) {
				pw.println("<h1 style=color:green;><center>*****----- Passenger Details -----*****</center></h1>");
				pw.println("<h1 style=color:green;><center>Your Booking Id : NSV"+res.getInt(1)+"</center></h1>");
				pw.println("<h1 style=color:green;><center>Passenger Name : "+res.getString(2)+"</center></h1>");
				pw.println("<h1 style=color:green;><center>Booking date & Time : "+current()+"</center></h1>");
				pw.println("<h1 style=color:green;><center>Departure Time : "+main()+"</center></h1>");
				pw.println("<h1 style=color:green;><center>From Location : "+res.getString(5)+"</center></h1>");
				pw.println("<h1 style=color:green;><center>To Destination : "+res.getString(7)+"</center></h1>");
				pw.println("<h1 style=color:green;><center>Destination Arrival Time : "+mains()+"</center></h1>");
				pw.println("<h1 style=color:green;><center>*****----- Happy Journey -----*****</center></h1>");
				
			}else {
				pw.println("error");
			}
		} else {
			RequestDispatcher rd = req.getRequestDispatcher("BookingLogin.html");
			rd.include(req, resp);
		}
	} catch (Exception e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
} else {
	String delete = "delete from booking where mail=? AND password=?";
	
	try {
		Connection connect = DriverManager.getConnection(url);
		PreparedStatement ps = connect.prepareStatement(delete);
		String email= BookingLogin.email;
		String password= BookingLogin.password;
		ps.setString(1, email);
		ps.setString(2, password);
		int num = ps.executeUpdate();
		if (num!=0) {
			pw.println("<h1 style=color:red;><center>Data Deleted</center></h1>");
		} else {
			pw.println("<h1 style=color:red;><center>Data Not Deleted</center></h1>");

		}
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}
}
public static String main() 
{
SimpleDateFormat sdf = new SimpleDateFormat("HH:mm");
Date dt = new Date();
String time=sdf.format(Calendar.getInstance().getTime());
String hours = time.substring(0,2);
int tm = Integer.valueOf(hours);
tm+=gap;
if (tm<12)
	{
		ap=" AM";
	}
else
	{
	ap=" PM";
	}
if (tm>=24)
	{
	tm-=24;
if (tm<12)
	{
		ap=" AM";
	}
else
	{
	ap=" PM";
	}
	}
String tTime = tm+time.substring(2, 5)+ap;
return tTime;
}
public static String mains() 
{
SimpleDateFormat sdf = new SimpleDateFormat("HH:mm");
Date dt = new Date();
String time=sdf.format(Calendar.getInstance().getTime());
String hours = time.substring(0,2);
int tm = Integer.valueOf(hours);
tm+=gaps;
if (tm<12)
	{
		ap=" AM";
	}
else
	{
	ap=" PM";
	}
if (tm>=24)
	{
	tm-=24;
if (tm<12)
	{
		ap=" AM";
	}
else
	{
	ap=" PM";
	}
	}
String t = tm+(time.substring(2, 5)+ap);
return t;
}
public static String current() 
{
SimpleDateFormat sdf = new SimpleDateFormat("HH:mm");
Date dt = new Date();
String time=sdf.format(Calendar.getInstance().getTime());
String hours = time.substring(0,2);
int tm = Integer.valueOf(hours);
if (tm<12)
	{
		ap=" AM";
	}
else
	{
	ap=" PM";
	}
if (tm>=24)
	{
	tm-=24;
	}
String tT = tm+time.substring(2, 5)+ap;
SimpleDateFormat sdf1 = new SimpleDateFormat("YYYY-MMM-dd & HH:mm");
String time1=sdf1.format(Calendar.getInstance().getTime());
return time1+ap;
}
}
