package com.springproject.LearningSpringDispactcher.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Data
@NoArgsConstructor
public class StudentDto {
    private long id;
    private String name;
    private String email;
}
