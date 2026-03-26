package com.test;

public class Main {
    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();
        dao.addStudent(1, "Saranya", "saranya@gmail.com");
        dao.getStudentById(1);
        dao.getAllStudents();
        dao.updateStudentEmail(1, "newmail@gmail.com");
        dao.deleteStudent(1);
    }
}
