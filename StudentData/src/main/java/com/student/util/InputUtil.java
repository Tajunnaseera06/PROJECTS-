package com.student.util;

import com.student.dto.StudentDTO;
import com.student.enums.Gender;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Scanner;

public class InputUtil {


        public static int acceptMenuOption(Scanner sc) {
            System.out.println(" 1 INSERT");
            System.out.println("2  UPDATE");
            System.out.println("3 FIND");
            System.out.println("4 DELETE");
            System.out.println("5 FINDALL");
            int menuOption = sc.nextInt();
            if (menuOption == 1 || menuOption == 2 || menuOption == 3 || menuOption == 4 || menuOption == 5) {
                return menuOption;
            } else {
                return acceptMenuOption(sc);
            }
        }

        public static boolean wantToContinue(Scanner sc) {
            System.out.println("Press Y to continue and N to exit.");
            char choice = sc.next().toUpperCase().charAt(0);
            return 'Y' == choice;
        }

        public static StudentDTO acceptStudentDetailsToSave(Scanner sc) {
            System.out.println("Enter serial no:");
            int Serialno = sc.nextInt();
            System.out.println("Enter  name:");
            String Name = sc.next();
            System.out.println("Enter regno:");
            String Regno = sc.next();
            System.out.println("Enter gender :" + Arrays.asList(Gender.values()).toString());
            String gender = sc.next().toUpperCase();
             System.out.println("Enter email id :");
            String Email = sc.next();
             System.out.println("Enter date of birth  (dd-MM-yyyy):");
            String DateOfBirth = sc.next();

            try {
                StudentDTO studentDTO = new StudentDTO();
                studentDTO.setSerialno(StudentDTO.getSerialno());
                studentDTO.setName(StudentDTO.getName());
                studentDTO.setRegno(StudentDTO.getRegno());
                studentDTO.setGender(Gender.valueOf(gender));
                studentDTO.setEmail(StudentDTO.getEmail());
                studentDTO.setDateOfBirth(convertStringToDate(DateOfBirth));

                return studentDTO;
            } catch (Exception exception) {
                System.out.println(exception.getMessage());
                return acceptStudentDetailsToSave(sc);
            }
        }




    private static LocalDate convertStringToDate(String DateOfBirth) {
            DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            return LocalDate.parse( DateOfBirth, format);
        }

        public static int acceptstudentSerialnoToOperate(Scanner scanner) {
            System.out.println("Enter  serial no:");
            return scanner.nextInt();
        }

        public static String acceptStudentDetailsToUpdate(Scanner scanner) {
            System.out.println("Enter updated name of student:");
            return scanner.next();
        }


        public static String acceptstudentEmailoToOperate(Scanner sc) {
        System.out.println("Enter updated name of student:");
        return sc.next();
    }

    public static int acceptstudentRegnoToOperate(Scanner sc) {
        System.out.println("Enter updated name of student:");
return sc.nextInt();

    }
}



