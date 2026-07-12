package com.student;

import com.student.dto.StudentDTO;
import com.student.service.StudentService;
import com.student.service.impl.StudentServiceImpl;
import com.student.util.InputUtil;

import java.util.List;
import java.util.Scanner;

public class  Main {
    private StudentService studentService ;

 public static void main(String[]args){

                 Main m= new Main();
                m.run();
            }
                   public void run() {
                        StudentService ownerService = new StudentServiceImpl();
                        try (Scanner sc = new Scanner(System.in)) {
                            do {
                                System.out.println("Hi!");
                                int menuOption = InputUtil.acceptMenuOption(sc);
                                switch (menuOption) {
                                    case 1:
                                        StudentDTO studentDTO = InputUtil.acceptStudentDetailsToSave(sc);
                                        studentService.saveStudent(studentDTO);
                                        System.out.println("Student has been saved successfully.");
                                        break;
                                    case 2:
                                        String studentEmail = InputUtil.acceptstudentEmailoToOperate(sc);
                                         studentDTO = studentService.findStudent(studentEmail);
                                        System.out.println("Student found successfully.");
                                        System.out.println(studentDTO);
                                        break;
                                    case 3:
                                        int studentRegno = InputUtil.acceptstudentRegnoToOperate(sc);
                                        String Name = InputUtil.acceptStudentDetailsToUpdate(sc);
                                        studentService.updateStudentDetails(studentRegno, Name);
                                        System.out.println("Student details have been updated successfully.");
                                        break;
                                    case 4:
                                       int  studentSerialno = InputUtil.acceptstudentSerialnoToOperate(sc);
                                        studentService.deleteStudent(studentSerialno);
                                        System.out.println("Students has been deleted successfully.");
                                        break;
                                    case 5:
                                        List<StudentDTO> studentDTOList = ownerService.findAllStudents();
                                        System.out.println("There are " + studentDTOList.size() + " studens.");
                                        studentDTOList.forEach(System.out::println);
                                        break;
                                    default:
                                        System.out.println("Invalid option entered.");
                                }
                            } while (InputUtil.wantToContinue(sc));

                        } catch (Exception exception) {
                            System.out.println(exception.getMessage());
                        }
                    }
                }

