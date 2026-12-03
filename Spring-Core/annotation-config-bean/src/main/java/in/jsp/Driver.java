package in.jsp;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {
	public static void main(String[] args) {
		ApplicationContext ac=new AnnotationConfigApplicationContext(Config.class);
		System.out.println(ac);
		
		//Demo demo=ac.getBean(Demo.class);
		Demo demo = ac.getBean("myBean", Demo.class);
		System.out.println(demo);
		
	}
}
