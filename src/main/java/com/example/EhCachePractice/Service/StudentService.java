package com.example.EhCachePractice.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;

import com.example.EhCachePractice.Entity.Student;
import com.example.EhCachePractice.Repository.StudentRepo;

@Service
public class StudentService {
	@Autowired
	StudentRepo repo;
	@Cacheable(value="students")
	public List<Student> getAllStudents() {
		System.out.println("db hit");
		return repo.findAll();
	}

	public String postAllStudents(Student std) {
		if(!repo.existsById(std.getRollno()))
		{
			System.out.println("db hit");
			repo.save(std);
			return "saved successful";
		}
		else {
			return "this students rollnumber already exists" ;
		}
		}
	@Cacheable(value = "students",key="#rollno")
	public Optional<Student> getByIdStudents(int rollno) {
		if(repo.existsById(rollno))
		{
			System.out.println("db hit");
				return repo.findById(rollno);
		}
		return null;
	}
	@CachePut(value ="students",key="#std.getRollno()")
	@CacheEvict(value="students", allEntries=true)
	public Student putAllStudents(Student std) {
		if(repo.existsById(std.getRollno()))
		{
			System.out.println("db hit");
		return	repo.save(std);
		}
		return null;
	}
	@Caching(evict = {
			@CacheEvict(value="students", key="#rollno"),
			@CacheEvict(value="students", allEntries=true)
	})
	
	public String delAllstudents(int rollno) {
		if(repo.existsById(rollno))
		{
			repo.deleteById(rollno);
		}
		return null;
	}
	
	}


