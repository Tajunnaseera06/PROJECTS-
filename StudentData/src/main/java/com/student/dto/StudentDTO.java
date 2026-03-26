package com.student.dto;

import com.student.enums.Gender;

import java.time.LocalDate;

public class StudentDTO {

        private int serialno;
        private String name;
       private int regno;
        private Gender gender;
        private String email;
        private LocalDate dateOfBirth;

    public static int getSerialno() {
        return  getSerialno();
    }

    public void setSerialno(int serialno) {
        this.serialno = serialno;
    }

    public static String getName() {
        return getName();
    }

    public void setName(String name) {
        this.name = name;
    }

    public static int getRegno() {
        return getRegno() ;
    }

    public void setRegno(int regno) {
        this.regno = regno;
    }

    public static String getGender() {
        return getGender() ;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public static String getEmail() {
        return  getEmail();
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public static String getDateOfBirth() {
        return  getDateOfBirth();
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    @Override
    public String toString() {
        return "StudentDTO{" +
                "serialno=" + serialno +
                ", name='" + name + '\'' +
                ", regno=" + regno +
                ", gender=" + gender +
                ", email='" + email + '\'' +
                ", dateOfBirth=" + dateOfBirth +
                '}';
    }
}

