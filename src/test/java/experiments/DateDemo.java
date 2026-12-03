package experiments;

import java.util.Date;

public class DateDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Date date=new Date();
		System.out.println(date.toString().replace(" ", "_").replace(":", "_"));
		System.out.println(date);

	}

}
