package in.jsp;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class Student {

    public Student() {
        System.out.println("Student object created");
    }

    public void study() {
        System.out.println("Student is studying");
    }
}