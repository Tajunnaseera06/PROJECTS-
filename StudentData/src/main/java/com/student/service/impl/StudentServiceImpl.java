package com.student.service.impl;

import java.util.List;
import java.util.Objects;

import com.student.config.PropertiesConfig;
import com.student.dto.StudentDTO;
import com.student.exception.DuplicateStudentException;
 import com.student.exception.StudentNotFoundException;
import com.student.repository.StudentRepository;
import com.student.service.StudentService;
import com.student.repository.impl.StudentRepositoryImpl;


public class StudentServiceImpl implements StudentService {

    private StudentRepository studentRepository;
    private static final String STUDENT_ALREADY_EXISTS = "student.already.exists";
    private static final String STUDENT_NOT_FOUND = "student.not.found";


    private static final PropertiesConfig PROPERTIES_CONFIG = PropertiesConfig.getInstance();

    public StudentServiceImpl() {
        this.studentRepository = new StudentRepositoryImpl();
    }



    @Override
    public void saveStudent(StudentDTO studentDTO) throws DuplicateStudentException {
         StudentDTO existingStudent = studentRepository.findStudent(String.valueOf(StudentDTO.getRegno()));
        if (Objects.nonNull(existingStudent)) {
                throw new DuplicateStudentException(String.format(PROPERTIES_CONFIG.getProperty(STUDENT_ALREADY_EXISTS), studentDTO.getRegno()));
        }
        studentRepository.saveStudent(studentDTO);

    }



    @Override
    public StudentDTO findStudent(String Email)throws StudentNotFoundException {
        StudentDTO student = studentRepository.findStudent( Email);
        if (Objects.isNull(student)) {
             throw new StudentNotFoundException(String.format(PROPERTIES_CONFIG.getProperty(STUDENT_NOT_FOUND), Email) );
        }
        return student;
    }

    @Override
    public void updateStudentDetails(int Regno, String Name ) throws StudentNotFoundException {
        StudentDTO student = studentRepository.findStudent(String.valueOf(Regno));
        if (Objects.isNull(student)) {
            throw new StudentNotFoundException(String.format(PROPERTIES_CONFIG.getProperty(STUDENT_NOT_FOUND),Regno));
        }
        studentRepository.updateStudentDetails(Regno, Name);

    }

    @Override
    public void deleteStudent(int studentSerialno) throws StudentNotFoundException  {
        StudentDTO student = studentRepository.findStudent(String.valueOf(studentSerialno));
        if (Objects.isNull(student)) {
            throw new StudentNotFoundException(String.format(PROPERTIES_CONFIG.getProperty(STUDENT_NOT_FOUND), studentSerialno));
        }
        studentRepository.deleteStudent( studentSerialno);
    }

    @Override
    public List<StudentDTO> findAllStudents() {

        return studentRepository.findAllStudents();
    }

}
























































//    @Override
//        public List<StudentDTO> findAllStudents() {
//            return studentRepository.findAllStudents();
//        }
//    }
//
