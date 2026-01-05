package com.ashish.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentDTO {

    private Integer studentId;
    private String studentName;
    private String studentGender;
    private Double studentFee;
}
