package com.ashish.mapper;

import com.ashish.dto.StudentDTO;
import com.ashish.entity.Student;

public class StudentMapper {

    // DTO-> Entity
    public static Student changeToEntity(StudentDTO studentDTO) {
        Student student=new Student();
        student.setStudentId(studentDTO.getStudentId());
        student.setStudentName(studentDTO.getStudentName());
        student.setStudentGender(studentDTO.getStudentGender());
        student.setStudentFee(studentDTO.getStudentFee());
        return student;

    }

    // Entity-> DTO
    public static StudentDTO changeToDTO(Student student) {
        StudentDTO studentDto=new StudentDTO();
        studentDto.setStudentId(student.getStudentId());
        studentDto.setStudentName(student.getStudentName());
        studentDto.setStudentGender(student.getStudentGender());
        studentDto.setStudentFee(student.getStudentFee());
        return studentDto;
    }
}
