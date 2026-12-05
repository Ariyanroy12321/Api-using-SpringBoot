package com.springproject.LearningSpringDispactcher.Controller;

import com.springproject.LearningSpringDispactcher.Dto.NewStudentReqDto;
import com.springproject.LearningSpringDispactcher.Dto.StudentDto;
import com.springproject.LearningSpringDispactcher.Services.implementation.StudentService;
import com.springproject.LearningSpringDispactcher.repository.StudentRepo;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;
    private final StudentRepo studentRepo;

    @GetMapping
    public ResponseEntity<List<StudentDto>> getAllStudent()
    {
        return ResponseEntity.status(HttpStatus.OK).body(studentService.getAllStudent());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentDto> getStudentById(@PathVariable long id)
    {
        return ResponseEntity.status(HttpStatus.OK).body(studentService.getStudentById(id));
    }

    @PostMapping
    public ResponseEntity<StudentDto> postNewStudent(@RequestBody @Valid NewStudentReqDto newStudentReqDto)
    {
        StudentDto student=studentService.postStudent(newStudentReqDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(student);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable long id)
    {
        studentService.deleteStudentById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentDto> updateStudent(@PathVariable long id,@RequestBody NewStudentReqDto newStudentReqDto)
    {
        StudentDto student=studentService.updateStudent(id,newStudentReqDto);
        return ResponseEntity.status(HttpStatus.OK).body(student);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<StudentDto> partialUpdateStudent(@PathVariable long id,@RequestBody Map<String, Object> newData)
    {
        StudentDto student=studentService.partialUpdateStudent(id,newData);
        return ResponseEntity.status(HttpStatus.OK).body(student);
    }

}
