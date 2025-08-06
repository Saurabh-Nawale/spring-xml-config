package reference;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Maintest {
    public static void main(String[] args) {
        ApplicationContext context=new ClassPathXmlApplicationContext("java/reference/refapplicationContext.xml");
   A temp=(A) context.getBean("aref");
        System.out.println(temp.getX());
    }
}
