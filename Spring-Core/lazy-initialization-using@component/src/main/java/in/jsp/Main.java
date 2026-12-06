package in.jsp;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

    public static void main(String[] args) {

        System.out.println("Main method started");

        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        System.out.println("Spring container started");

        System.out.println("Requesting Student bean");

        Student s = context.getBean(Student.class);

        s.study();

        context.close();
    }
}