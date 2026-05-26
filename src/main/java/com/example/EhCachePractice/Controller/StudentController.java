package com.example.EhCachePractice.Controller;

import java.security.PublicKey;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.EhCachePractice.Entity.Student;
import com.example.EhCachePractice.Service.StudentService;

@RestController
public class StudentController {
	 @Autowired
	StudentService service;
	 @GetMapping("/students")
	 public List<Student> getAllStudents()
	 {
		 return service.getAllStudents();
	 }
	 @PostMapping("/students")
	 public String  postAllStudents(@RequestBody Student std) {
		 return service.postAllStudents(std);
	 }
	 @GetMapping("/students/{rollno}")
	 public Optional<Student> getByIdStudents(@PathVariable("rollno") int rollno)
	 {
		 return service.getByIdStudents(rollno);
	 }
	 @PutMapping("/students")
	 public Student  putAllStudents(@RequestBody Student std) {
		 return service.putAllStudents(std);
	 }
	 @DeleteMapping("students/{rollno}")
	 public String delAllstudents(@PathVariable("rollno") int rollno)
	 {
		 return service.delAllstudents(rollno);
	 }
	 

}
