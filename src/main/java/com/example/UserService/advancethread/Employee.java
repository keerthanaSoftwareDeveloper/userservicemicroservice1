package com.example.UserService.advancethread;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.*;

class Employee1 {
    int id;
    String name;
    String department;
    double salary;
    LocalDate joiningDate;
    int age;
    String gender;

    public Employee1(int i, String keerthana, String it, double v, String s, int i1, String female) {
        id = i;
        name = keerthana;
        department = it;
        salary = v;
        joiningDate = LocalDate.now();
        age = i1;
        gender = female;

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public LocalDate getJoiningDate() {
        return joiningDate;
    }

    public void setJoiningDate(LocalDate joiningDate) {
        this.joiningDate = joiningDate;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    @Override
    public String toString() {
        return "Employee1{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", department='" + department + '\'' +
                ", salary=" + salary +
                ", joiningDate=" + joiningDate +
                ", age=" + age +
                ", gender='" + gender + '\'' +
                '}';
    }
}


 class Solution{
   public static void main(String[] args) {
       int id;
       String name;
       String department;
       double salary = 0;
       LocalDate joiningDate;
       int age;
       String gender;
//       Count male and female employees in each department
       List<Employee1> employee= Arrays.asList(new Employee1(1,"keerthana","it",23000.0,"22/18/2020",26,"Female"),
                                              new Employee1(2,"deepak","it",45000.0,"22/18/2020",28,"Male"),
                                              new Employee1(3,"deepak","it",25000.0,"22/18/2020",28,"Female"),
                                               new Employee1(4,"deepak","cse",25000.0,"22/18/2020",28,"Male"));
//       1?? Find highest paid employee in each department.

      Map<String,Optional<Employee1>> emp=employee.stream().
              collect(Collectors.groupingBy(Employee1::getDepartment,Collectors.maxBy(Comparator.comparing(Employee1::getSalary))));
       System.out.println((emp));


//       Find department with highest total salary expense

       Map<String,Double> map=employee.stream().collect(Collectors.groupingBy(Employee1::getDepartment,
               Collectors.summingDouble(Employee1::getSalary)));

       Optional<Map.Entry<String,Double>> res=map.entrySet().stream().max(Map.Entry.comparingByValue());
       System.out.println(res);
       System.out.println(map);
   }
}