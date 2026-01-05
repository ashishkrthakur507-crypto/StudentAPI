package com.ashish.service;

import com.ashish.dto.StudentDTO;

public interface IStudentService {

    public String saveStudentData(StudentDTO studentDto);
    public StudentDTO getStudentData(Integer sid);
    public StudentDTO updateStudentDetails(Integer sid,StudentDTO studentDto);
    public String deletedStudentDetails(Integer sid);
    public StudentDTO findByName(String name);
}
