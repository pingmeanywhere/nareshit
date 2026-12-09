package com.projects.day6.employeeManagement;


class Employee {

    int id;
    String name;
    String dept;
    double salary;
    int age;
    String city;
    String joindate;

    public Employee(int id, String name, String dept, double salary, int age, String city, String joindate) {
        this.id = id;
        this.name = name;
        this.dept = dept;
        this.salary = salary;
        this.age = age;
        this.city = city;
        this.joindate = joindate;
    }

    @Override
    public String toString() {
        return "id : " + id +
                "\nname : " + name +
                "\ndept : " + dept +
                "\nsalary : " + salary +
                "\nage : " + age +
                "\ncity : " + city +
                "\njoindate : " + joindate;
    }
}
