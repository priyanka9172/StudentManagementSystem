package com.priya.StudentsManagementSystem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.priya.StudentsManagementSystem.entity.Student;
import com.priya.StudentsManagementSystem.service.studentservice;

@Controller
public class homeController{
	@Autowired
	
	
	 private studentservice service;
	@GetMapping("/home")
	public String home() {
		return "home";
	}
	@GetMapping("/students")
	public String getAllStudent(Model model) {
		model.addAttribute("Student",service.getAllstudents());
		
		return "student";
		
		
	}
	@GetMapping("/students/new")
	public String createStudentForm(Model model) {
		Student student=new Student();
		model.addAttribute("student",student);
		
		return "create-student";
		
	}
	
	@PostMapping("/students")
	public String saveStudent(@ModelAttribute("student") Student student) {
	    service.saveStudent(student);
	    return "redirect:/students";
	}

	@GetMapping("/students/{id}")
	public String deleteStudent(@PathVariable int id) {
		service.deleteStudentById(id);
		return "redirect:/students";
	}
	@GetMapping("/students/edit/{id}")
	public String editStudentForm(@PathVariable int id, Model model) {
		model.addAttribute("student", service.getStudentById(id));
		return "edit-student";
	}

	@PostMapping("/students/{id}")
	public String updateStudent(@PathVariable int id, @ModelAttribute("student") Student student) {
		Student existingStudent = service.getStudentById(id);
		existingStudent.setId(id);
		existingStudent.setFirstName(student.getFirstName());
		existingStudent.setLastName(student.getLastName());
		existingStudent.setEmail(student.getEmail());

		service.updateStudent(existingStudent);
		return "redirect:/students";
	}

		
	}

