package com.priya.StudentsManagementSystem.service;
import java.util.List;
import com.priya.StudentsManagementSystem.entity.Student;

public interface  studentservice {
	public List<Student>getAllstudents();
	Student saveStudent(Student student);
	void deleteStudentById(int id);
	Student getStudentById(int id);
	Student updateStudent(Student student);


	

	
	

}
