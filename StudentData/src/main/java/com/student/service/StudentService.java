package com.student.service;

import com.student.dto.StudentDTO;
import com.student.exception.DuplicateStudentException;
import com.student.exception.StudentNotFoundException;

import java.util.List;

public interface StudentService {
    void saveStudent( StudentDTO studentDTO) throws DuplicateStudentException;


    StudentDTO findStudent(String Email)throws StudentNotFoundException;

    void updateStudentDetails(int studentRegno, String Name)throws StudentNotFoundException;

    void deleteStudent(int studentSerialno) throws StudentNotFoundException;

    List<StudentDTO> findAllStudents();
}
