package andreapascarella.u5d1homework;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootApplication
public class U5d1homeworkApplication {

    public static void main(String[] args) {

        SpringApplication.run(U5d1homeworkApplication.class, args);

        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(U5d1homeworkApplication.class);
        
        System.out.println(ctx.getBean("Menu"));
    }

}
