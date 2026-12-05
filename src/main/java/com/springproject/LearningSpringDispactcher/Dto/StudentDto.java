package com.springproject.LearningSpringDispactcher.Dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Data
@NoArgsConstructor
public class StudentDto {
    private long id;
    @Size(max = 20, min = 3,message = "Size sould be between 3-20")
    @NotBlank(message = "Name required")
    private String name;
    @Email
    @NotBlank(message = "Email required")
    private String email;
}
