package springStereotype;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class test {
    public static void main(String[] args) {
        //TODO auto-generated method stub

        ApplicationContext con=
                new ClassPathXmlApplicationContext("springStereotype.xml");
        student student = con.getBean("ob", springStereotype.student.class);
//        System.out.println(Student1);
//        System.out.println(Student1.getAddress());
//        System.out.println(Student1.getAddress().getClass().getName());

//        System.out.println(Student1.hashCode());

        student student2 =con.getBean("ob", student.class);
//        System.out.println(student2.hashCode());

        Teacher t1 = con.getBean("teacher",Teacher.class);
        Teacher t2 = con.getBean("teacher",Teacher.class);

        System.out.println(t1.hashCode());
        System.out.println(t2.hashCode());

    }
}
