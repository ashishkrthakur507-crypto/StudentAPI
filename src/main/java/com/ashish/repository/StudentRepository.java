package com.ashish.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ashish.dto.StudentDTO;
import com.ashish.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer>{

    Optional<Student> findByStudentName(String ename);
}
