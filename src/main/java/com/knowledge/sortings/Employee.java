package com.knowledge.sortings;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Employee {
    private int id;
    private String name;
    private double salary;
    private LocalDateTime joinDate;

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

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public LocalDateTime getJoinDate() {
        return joinDate;
    }

    public void setJoinDate(LocalDateTime joinDate) {
        this.joinDate = joinDate;
    }

    public Employee(int id, String name, double salary, LocalDateTime joinDate) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.joinDate = joinDate;
    }

    public String toString(){
        return "Employee{id=" + id + ", name='" + name + "', salary=" + salary + ", joinDate=" + joinDate + "}";
    }
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(1, "Alex", 5000, LocalDateTime.now()));
        employees.add(new Employee(2, "Brian", 7000, LocalDateTime.now().minusDays(10)));
        employees.add(new Employee(3, "Charlie", 6000, LocalDateTime.now().minusMonths(1)));


        //employees.forEach(System.out::println);

        System.out.println("sort by name");
        employees.stream().sorted(Comparator.comparing(Employee::getName)).forEach(System.out::println);
        System.out.println("sort by salary");
        employees.stream().sorted(Comparator.comparing(Employee::getSalary)).forEach(System.out::println);
        System.out.println("sort by join date");
        employees.stream().sorted(Comparator.comparing(Employee::getJoinDate)).forEach(System.out::println);

        // use filters
        System.out.println("filter by today's join date");
        employees.stream().filter(date -> date.getJoinDate().isEqual(LocalDateTime.now())).sorted().forEach(System.out::println);

    }
}
