package bus.works;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class ForTime {

	public static void main(String[] args) {
		main();
	}
	public static void main() {
		

		SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
		Date dt = new Date();
		String time=sdf.format(Calendar.getInstance().getTime());
		//System.out.println(time);
		System.out.println(time(time));
	}
	public static String time(String time) {
		
		String hours = time.substring(0, 2);
		int tm = Integer.valueOf(hours);
		
		  tm=tm+10; 
		  if (tm>=24) { 
			  tm=tm-24; 
			  }
		 
		String tTime = tm+time.substring(2, 7);
		return tTime;
	}

}
