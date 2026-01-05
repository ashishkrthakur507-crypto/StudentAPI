package com.ashish.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ashish.dto.StudentDTO;
import com.ashish.service.IStudentService;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private IStudentService studentSerive;

    @PostMapping("/insert")
    public ResponseEntity<String> insertStudentDetails(@RequestBody StudentDTO studentDto) {
        String saveStudentData = studentSerive.saveStudentData(studentDto);
        System.out.println("It is for inserting the student details: " + saveStudentData);
        return new ResponseEntity<String>(saveStudentData,HttpStatus.CREATED);
    }

    @GetMapping("/get/{sid}")
    public ResponseEntity<StudentDTO> getStudentDetails(@PathVariable Integer sid){
        StudentDTO studentData = studentSerive.getStudentData(sid);
        System.out.println("It is for getting the student details: " + studentData);
        System.out.println(studentData.toString());
        return new ResponseEntity<StudentDTO>(studentData,HttpStatus.OK);
    }

    @PutMapping("/update/{sid}")
    public ResponseEntity<StudentDTO> updateStudentDetails(@PathVariable Integer sid,@RequestBody StudentDTO studentDto){
        StudentDTO updateStudentDetails = studentSerive.updateStudentDetails(sid, studentDto);
        System.out.println("It is for updating the student details: " + updateStudentDetails);
        return new ResponseEntity<StudentDTO>(updateStudentDetails,HttpStatus.OK);
    }

    @DeleteMapping("delete/{sid}")
    public ResponseEntity<String> deleteStudentDetilas(@PathVariable Integer sid){
        String deletedStudentDetails = studentSerive.deletedStudentDetails(sid);
        System.out.println("It is for deleting the student details: " + deletedStudentDetails);
        return new ResponseEntity<String>(deletedStudentDetails,HttpStatus.OK);
    }

    @GetMapping("/find/{sname}")
    public ResponseEntity<StudentDTO> findByName(@PathVariable String sname){
        StudentDTO studentDTO = studentSerive.findByName(sname);
        System.out.println("It is for getting the student details: " + studentDTO);
        return new ResponseEntity<StudentDTO>(studentDTO,HttpStatus.OK);
    }

}
