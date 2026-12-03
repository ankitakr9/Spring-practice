package in.jsp;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {
	public static void main(String[] args) {
		BeanFactory bf=new ClassPathXmlApplicationContext("config.xml");
		//System.out.println(bf);
		Car c=(Car)bf.getBean("myCar");
		System.out.println(c.getBrand());
		System.out.println(c.getColor()); 
		System.out.println(c.getModel()); 
		System.out.println(c.getPrice()); 

		
	}
}
