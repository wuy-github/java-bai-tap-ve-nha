package com.fe.main;

import com.fe.dao.StudentDAO;
import com.fe.pojo.Student;

import java.util.List;

public class StudentMain {
    public static void main(String[] args){
        StudentDAO studentDAO = new StudentDAO("JPAs");
        System.out.println("---Them hoc sinh moi ---");
        Student student1 = new Student("Dang", "Quoc", 9);
        Student student2 = new Student("Nguyen", "Quoc", 8);
        studentDAO.save(student1);
        studentDAO.save(student2);
        System.out.println("Luu thanh cong");

        System.out.println("---Danh sach thanh vien ---");
        List<Student> students = studentDAO.getStudents();
        if (students.isEmpty()){
            System.out.println("Khong co thanh vien nao !!!");
        }
        else {
            students.forEach(System.out::println);
        }
        studentDAO.close();
    }
}
