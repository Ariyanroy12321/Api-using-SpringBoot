package com.springproject.LearningSpringDispactcher.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class NewStudentReqDto {
    private String name;
    private String email;
}
