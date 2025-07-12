package com.example.First.Spring.Application.Student;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;

public class StudentService {
    public List<Student> GetStudents()
    {
        return List.of
                (
                        new Student(
                                1L,"Ronell","Ronell3281@gmail.com", LocalDate.of(2000, Month.FEBRUARY,5),25
                        )
                );
    }
}
