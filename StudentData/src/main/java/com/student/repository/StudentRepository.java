package com.student.repository;

import com.student.dto.StudentDTO;

 import java.util.List;

public interface StudentRepository {


    void saveStudent(StudentDTO  student);

     StudentDTO findStudent(String studentEmail);

    void updateStudentDetails(int studentRegno, String Name);

    void deleteStudent(int studentSerialno );

    List<StudentDTO> findAllStudents();
}
