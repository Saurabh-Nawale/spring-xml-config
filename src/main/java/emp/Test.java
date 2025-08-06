package emp;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
    public static void main(String[] args) {
        ApplicationContext context= new ClassPathXmlApplicationContext("applicationContext.xml");
       Emp emp1=(Emp)  context.getBean("emp1");
        System.out.println(emp1.getEmpName());
       System.out.println(emp1.getPhones());
        System.out.println(emp1.getAddresse());
        System.out.println(emp1.getCources());
    }
}
