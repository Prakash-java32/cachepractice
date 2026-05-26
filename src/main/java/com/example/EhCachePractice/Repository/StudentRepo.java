package com.example.EhCachePractice.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.EhCachePractice.Entity.Student;

@Repository
public interface StudentRepo extends JpaRepository<Student, Integer> {

}
