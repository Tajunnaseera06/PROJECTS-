package com.student.util;

import com.student.dto.StudentDTO;
import com.student.enums.Gender;

import java.sql.ResultSet;
import java.sql.SQLException;

public class MapperUtil {
    public static StudentDTO convertStudentResultSetToDto(ResultSet resultSet) throws SQLException {

        StudentDTO student = new StudentDTO();
                student.setSerialno(resultSet.getInt("serialno"));
                student.setName(resultSet.getString("name"));
                student.setRegno(resultSet.getInt("regno"));
                student.setGender(Gender.valueOf( resultSet.getString("gender")));
                student.setEmail( resultSet.getString("email"));
                student.setDateOfBirth( resultSet.getDate("dob").toLocalDate());
                return student;
            }
        }


