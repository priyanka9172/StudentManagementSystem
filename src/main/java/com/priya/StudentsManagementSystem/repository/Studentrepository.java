package com.priya.StudentsManagementSystem.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.priya.StudentsManagementSystem.entity.Student;
@Repository

public interface Studentrepository extends JpaRepository<Student,Integer>
{

	public class Student {

	}

}
