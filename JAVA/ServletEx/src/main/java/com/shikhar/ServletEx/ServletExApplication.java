package com.shikhar.ServletEx;

import org.apache.catalina.LifecycleException;
import org.apache.catalina.startup.Tomcat;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.apache.catalina.Context;
//@SpringBootApplication
public class ServletExApplication {

	public static void main(String[] args) throws LifecycleException {
		//SpringApplication.run(ServletExApplication.class, args);
		System.out.println("Hello world");
		Tomcat tomcat=new Tomcat();
		tomcat.setPort(8081);

		Context context=tomcat.addContext("",null);
		Tomcat.addServlet(context, "HelloServlet", new HelloServlet());
		context.addServletMappingDecoded("/hello", "HelloServlet");

		tomcat.start();
		tomcat.getServer().await();
	}

}
