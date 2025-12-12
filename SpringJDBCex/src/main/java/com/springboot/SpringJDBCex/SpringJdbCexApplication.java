package com.springboot.SpringJDBCex;

import com.springboot.SpringJDBCex.model.Student;
import com.springboot.SpringJDBCex.service.StudentService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.List;

@SpringBootApplication
public class SpringJdbCexApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(SpringJdbCexApplication.class, args);

//        Student s = context.getBean(Student.class);
//        s.setRollNo(9);
//        s.setName("Eashwar");
//        s.setMarks(90);

        StudentService service = context.getBean(StudentService.class);

//        service.addStudent(s);

        List<Student> students = service.getStudents();
        System.out.println(students);

	}

}
