package com.spring;

import com.spring.config.AppConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );

        // Java based configuration

        ApplicationContext javaContext=new AnnotationConfigApplicationContext(AppConfig.class);
        Alien aln=javaContext.getBean(Alien.class);
        aln.getAge();
        aln.code();

        // Desktop dest=javaContext.getBean("desktop",Desktop.class);
        // dest.compile();

        // Desktop dest1=javaContext.getBean("desktop",Desktop.class);
        // dest1.compile();

        //XML based Configuration 

        // ApplicationContext context=new ClassPathXmlApplicationContext("spring.xml");
        // Alien obj1=(Alien)context.getBean("alien");
        // obj1.code();
        // System.out.println(obj1.getAge());
        // Computer obj=context.getBean("com1",Desktop.class);    //if we have id in xml
        // Computer obj3=context.getBean(Computer.class);
        // Computer obj2=context.getBean(Desktop.class);

    }
}
