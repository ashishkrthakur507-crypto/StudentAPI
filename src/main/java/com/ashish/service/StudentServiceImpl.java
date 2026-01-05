package com.ashish.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ashish.dto.StudentDTO;
import com.ashish.entity.Student;
import com.ashish.error.StudentNotFoundException;
import com.ashish.mapper.StudentMapper;
import com.ashish.repository.StudentRepository;

@Service
public class StudentServiceImpl implements IStudentService{

    @Autowired
    private StudentRepository studentRepo;

    @Override
    public String saveStudentData(StudentDTO studentDto) {
        Student changeToEntity = StudentMapper.changeToEntity(studentDto);
        Student saveStudent = studentRepo.save(changeToEntity);
        return "Student Details saved with ID :"+saveStudent.getStudentId();
    }

    @Override
    public StudentDTO getStudentData(Integer sid) {
        Student studentDetials = studentRepo.findById(sid).orElseThrow(()-> new StudentNotFoundException("Invalid User ID!!"));
        return StudentMapper.changeToDTO(studentDetials) ;
    }

    @Override
    public StudentDTO updateStudentDetails(Integer sid,StudentDTO studentDto) {
        Student studentDetails = studentRepo.findById(sid).orElseThrow(()-> new StudentNotFoundException("Invalid User ID!!"));
        studentDetails.setStudentName(studentDto.getStudentName());
        studentDetails.setStudentGender(studentDto.getStudentGender());
        studentDetails.setStudentFee(studentDto.getStudentFee());
        Student updatedStudent = studentRepo.save(studentDetails);
        return StudentMapper.changeToDTO(updatedStudent) ;
    }

    @Override
    public String deletedStudentDetails(Integer sid) {
        Student studentDetails = studentRepo.findById(sid).orElseThrow(()-> new StudentNotFoundException("Invalid Student ID!!"));
        studentRepo.deleteById(sid);
        return sid+" Student Details Deleted SuccessFully...";
    }

    @Override
    public StudentDTO findByName(String name) {
        Student student = studentRepo.findByStudentName(name).orElseThrow(()-> new StudentNotFoundException(name+" Student is not Found!!"));
        StudentDTO changeToDTO = StudentMapper.changeToDTO(student);
        System.out.println(changeToDTO.toString());
        return changeToDTO;
    }

}
