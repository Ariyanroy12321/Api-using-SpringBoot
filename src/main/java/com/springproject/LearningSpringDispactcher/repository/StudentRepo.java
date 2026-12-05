package com.springproject.LearningSpringDispactcher.repository;

import com.springproject.LearningSpringDispactcher.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepo extends JpaRepository<Student,Long> {

    List<Student> id(long id);
}
