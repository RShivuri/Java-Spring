package com.example.First.Spring.Application;

import com.example.First.Spring.Application.Student.Student;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;

@SpringBootApplication
@RestController
public class FirstSpringApplication {

	public static void main(String[] args) {
		SpringApplication.run(FirstSpringApplication.class, args);
	}
	@GetMapping
	public List<Student> hello()
	{
		return List.of
				(
						new Student(
								1L,"Ronell","Ronell3281@gmail.com", LocalDate.of(2000, Month.FEBRUARY,5),25
						)
				);
	}

}
