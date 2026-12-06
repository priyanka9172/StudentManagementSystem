package com.priya.StudentsManagementSystem.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.priya.StudentsManagementSystem.entity.Student;
import com.priya.StudentsManagementSystem.repository.Studentrepository;
import com.priya.StudentsManagementSystem.service.studentservice;
@Service
public class serviceImpl implements studentservice {
	@Autowired
	
	Studentrepository Studentrepository;

	@Override
	public List<Student> getAllstudents() {
		return Studentrepository.findAll();
	}

	@Override
	public Student saveStudent(Student student) {
		return Studentrepository.save(student);
	
	}
	@Override
		public void deleteStudentById(int id) {
			Studentrepository.deleteById(id);
		}
	@Override
	public Student getStudentById(int id) {
		return Studentrepository.findById(id).get();
	}

	@Override
	public Student updateStudent(Student student) {
		return Studentrepository.save(student);
	}


	}
	


