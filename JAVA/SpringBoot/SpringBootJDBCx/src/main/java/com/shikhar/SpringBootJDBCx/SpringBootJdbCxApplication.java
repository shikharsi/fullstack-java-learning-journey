package com.shikhar.SpringBootJDBCx;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.shikhar.SpringBootJDBCx.Model.Student;
import com.shikhar.SpringBootJDBCx.Services.StudentService;

@SpringBootApplication
public class SpringBootJdbCxApplication {

	public static void main(String[] args) {
		ApplicationContext context=SpringApplication.run(SpringBootJdbCxApplication.class, args);

		System.out.println("Hello World...");

		Student s=context.getBean(Student.class);
		s.setRollNo(104);
		s.setName("Shikhar");
		s.setMarks(65);

		StudentService stuSer=context.getBean(StudentService.class);
		stuSer.addStudent(s);

		List<Student> students=stuSer.getStudents();
		System.out.println(students);
	}

}
