package com.springproject.LearningSpringDispactcher.Services.implementation;

import com.springproject.LearningSpringDispactcher.Dto.NewStudentReqDto;
import com.springproject.LearningSpringDispactcher.Dto.StudentDto;
import com.springproject.LearningSpringDispactcher.Services.StudentServices;
import com.springproject.LearningSpringDispactcher.entity.Student;
import com.springproject.LearningSpringDispactcher.repository.StudentRepo;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class StudentService implements StudentServices {

    private final StudentRepo studentRepo;
    private final ModelMapper modelMapper;

    @Override
    public List<StudentDto> getAllStudent() {
        List<Student> students= studentRepo.findAll();
        return students
                .stream()
                .map(student -> modelMapper.map(student, StudentDto.class))
                .toList();
    }

    @Override
    public StudentDto getStudentById(long id) {
        Student student=studentRepo.findById(id).orElseThrow(() -> new IllegalArgumentException("Id not found "+id));
        return modelMapper.map(student,StudentDto.class);
    }

    @Override
    public StudentDto postStudent(NewStudentReqDto newStudentReqDto) {
        Student student=modelMapper.map(newStudentReqDto, Student.class);
        Student st =studentRepo.save(student);
        return modelMapper.map(st, StudentDto.class);
    }

    @Override
    public void deleteStudentById(long id) {
        if(!studentRepo.existsById(id))
        {
            throw new IllegalArgumentException("Cannot find id :"+id);
        }
        studentRepo.deleteById(id);
    }

    @Override
    public StudentDto updateStudent(long id, NewStudentReqDto newStudentReqDto) {
        Student student=studentRepo.findById(id).orElseThrow(() -> new IllegalArgumentException("Cannot find id "+id));
        modelMapper.map(newStudentReqDto, student);
        Student st=studentRepo.save(student);
        return modelMapper.map(st,StudentDto.class);
    }

    @Override
    public StudentDto partialUpdateStudent(long id, Map<String, Object> newData) {
        Student student=studentRepo.findById(id).orElseThrow(() -> new IllegalArgumentException("Cannot find id "+id));

        newData.forEach((key,data) ->{
            switch(key)
            {
                case "name":
                    student.setName((String)data);
                    break;
                case "email":
                    student.setEmail((String)data);
                    break;
                default:
                    throw new IllegalArgumentException("Feild not found by "+key);
            }
        });
        Student st=studentRepo.save(student);
        return modelMapper.map(st,StudentDto.class);
    }

}
