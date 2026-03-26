package com.student.repository.impl;

import com.student.config.DatabaseConfig;
import com.student.dto.StudentDTO;
import com.student.exception.InternalServiceException;
import com.student.repository.StudentRepository;
import com.student.util.MapperUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentRepositoryImpl implements StudentRepository {

    @Override
    public void saveStudent(StudentDTO owner) {
        String sql = """
				insert into student_data
				(serialno,name,gender,regno,email,dateofbirth)
				values (?, ?, ?, ?, ?, ?)""";
        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql);) {
            preparedStatement.setInt( 1, StudentDTO.getSerialno());
            preparedStatement.setString(2,StudentDTO.getName());
            preparedStatement.setString(3,  StudentDTO.getGender());
             preparedStatement.setInt(4, StudentDTO.getRegno());
            preparedStatement.setString(5, StudentDTO.getEmail());
            preparedStatement.setString(6, StudentDTO.getDateOfBirth());


            preparedStatement.executeUpdate();
        } catch (ClassNotFoundException | SQLException exception) {
            throw new InternalServiceException(exception.getMessage());
        }


    }



    @Override
    public StudentDTO findStudent(String studentEmail) {
        String sql = "select * from student_data where Email = ?";
        StudentDTO student = null;
        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql); ){
            preparedStatement.setString(5, studentEmail);
                    ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                student = MapperUtil.convertStudentResultSetToDto(resultSet);
            }
        } catch (ClassNotFoundException | SQLException exception) {
            throw new InternalServiceException(exception.getMessage());
        }
        return student;
    }


    @Override
    public void updateStudentDetails(int StudentRegno, String Name) {
        String sql = "update student_data set  regno = ? where  name= ?";
        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql);) {
            preparedStatement.setString(1,Name );
            preparedStatement.setInt(2,StudentRegno  );
            preparedStatement.executeUpdate();
        } catch (ClassNotFoundException | SQLException exception) {
            throw new InternalServiceException(exception.getMessage());
        }

    }



    @Override
    public void deleteStudent(int StudentSerialno) {
        String sql = "delete from student_data where serialno = ?";
        try (Connection connection = DatabaseConfig.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql);) {
            preparedStatement.setInt(1, StudentSerialno );
            preparedStatement.executeUpdate();
        } catch (ClassNotFoundException | SQLException exception) {
            throw new InternalServiceException(exception.getMessage());
        }
    }

    @Override
    public List<StudentDTO> findAllStudents() {
        String sql = "select * from student_data";
        List<StudentDTO> studentList = new ArrayList<>();

        try (Connection connection = DatabaseConfig.getConnection();
             Statement statement = connection.createStatement();) {
            ResultSet resultSet = statement.executeQuery(sql);
            while (resultSet.next()) {
                StudentDTO  student = MapperUtil.convertStudentResultSetToDto(resultSet);
               studentList.add( student);
            }
        } catch (ClassNotFoundException | SQLException exception) {
            throw new InternalServiceException(exception.getMessage());
        }
        return studentList;
    }

}


