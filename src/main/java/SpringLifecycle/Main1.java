package SpringLifecycle;

import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main1 {
    public static void main(String[] args) {
       AbstractApplicationContext context= new ClassPathXmlApplicationContext("SpringLifecycle.xml");
//        //registering shutdown hook
//        context.registerShutdownHook();
//
//
//   Mango m1=(Mango) context.getBean("m1");
//        System.out.println(m1);
//
//
//        System.out.println("+++++++++++++++");
//       Pepsi p1=(Pepsi) context.getBean("p1");
//        System.out.println(p1);

       Example example=(Example) context.getBean("example");

        System.out.println(example);

   }
}
