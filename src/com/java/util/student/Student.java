package com.java.util.student;

import java.util.Objects;

public class Student {
   private  int id;
   private  String name;
   private  double marks;
   private  String dept;

    // Parameterized constructor
    public Student(int id, String name, double marks, String dept) {
        this.id = id;
        this.name = name;
        this.marks = marks;
        this.dept = dept;
    }

    
	// Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    public String getDept() {
        return dept;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }

    // toString
    @Override
    public String toString() {
        return "Student{" +
               "id=" + id +
               ", name='" + name + '\'' +
               ", marks=" + marks +
               ", dept='" + dept + '\'' +
               '}';
    }

    // hashCode
    @Override
    public int hashCode() {
        return Objects.hash(id, name, marks, dept);
    }
}
