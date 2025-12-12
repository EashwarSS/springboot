package com.spring;
import com.spring.config.AppConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        Alien obj = context.getBean(Alien.class);
//        obj.setAge(25);
        System.out.println(obj.getAge());
        obj.code();

//        Desktop dp = context.getBean("des", Desktop.class);
//        Desktop dp = context.getBean("desktop", Desktop.class);
//        dp.compile();

//        XML IMPLEMENTATION BELOW

//        ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");
//        Alien obj = context.getBean("alien", Alien.class);
//        obj.setAge(25);
//        System.out.println(obj.getAge());
//        obj.code();

//        Desktop obj1 = context.getBean("com2", Desktop.class);

    }

}
