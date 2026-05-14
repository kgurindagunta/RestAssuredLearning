package com.customRequests;

import java.util.List;

public class PostPojOCreation {

    private String name;
    private int age;
    private int salary;
    private boolean Married;

    public List<MarksPojo> getMarks() {
        return marks;
    }

    public void setMarks(List<MarksPojo> marks) {
        this.marks = marks;
    }

    private List<MarksPojo> marks;

    public PostPojOCreation(String name, int age, int salary, boolean Married, List<MarksPojo> marks){
        this.name =name;
        this.age = age;
        this.salary = salary;
        this.Married = Married;
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public boolean isMarried() {
        return Married;
    }

    public void setMarried(boolean married) {
        Married = married;
    }


}
