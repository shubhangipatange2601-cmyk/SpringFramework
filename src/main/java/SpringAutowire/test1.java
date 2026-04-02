package SpringAutowire;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class test1 {
    public static void main(String[] args) {
        ApplicationContext context= new ClassPathXmlApplicationContext("SpringAutowireconfig.xml");
      Emp1 emp1 =context.getBean("emp1", Emp1.class);
        System.out.println(emp1);
    }
}

