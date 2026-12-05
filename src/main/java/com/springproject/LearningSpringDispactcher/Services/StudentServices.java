package com.springproject.LearningSpringDispactcher.Services;

import com.springproject.LearningSpringDispactcher.Dto.NewStudentReqDto;
import com.springproject.LearningSpringDispactcher.Dto.StudentDto;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public interface StudentServices {
    List<StudentDto> getAllStudent();
    StudentDto getStudentById(long id);
    StudentDto postStudent(NewStudentReqDto newStudentReqDto);
    void deleteStudentById(long id);

    StudentDto updateStudent(long id, NewStudentReqDto newStudentReqDto);

    StudentDto partialUpdateStudent(long id, Map<String, Object> newData);
}
