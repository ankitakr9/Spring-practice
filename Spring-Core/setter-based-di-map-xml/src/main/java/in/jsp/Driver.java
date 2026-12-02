package in.jsp;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.support.ClassPathXmlApplicationContext;



public class Driver {
	public static void main(String[] args) {
		BeanFactory bf= new ClassPathXmlApplicationContext("config.xml");
        
        Restaurant r=(Restaurant) bf.getBean("res",Restaurant.class);
        System.out.println(r.getLoc());
        System.out.println(r.getName());
        System.out.println(r.getDishes());
	}
}
