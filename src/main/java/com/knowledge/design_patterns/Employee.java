package com.knowledge.design_patterns;
// builder
class Employee {

    private final int id;
    private final String name;
    private final String dept;
    private final double salary;

    private Employee(Builder builder) {
        this.id = builder.id;
        this.name = builder.name;
        this.dept = builder.dept;
        this.salary = builder.salary;
    }

    public static class Builder {
        private int id;
        private String name;
        private String dept;
        private double salary;

        public Builder id(int id) {
            this.id = id;
            return this;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder dept(String dept) {
            this.dept = dept;
            return this;
        }

        public Builder salary(double salary) {
            this.salary = salary;
            return this;
        }

        public Employee build() {
            return new Employee(this);
        }
    }

    public static void main(String[] args) {
        Employee employee = new Builder()
                .id(1)
                .name("John Doe")
                .dept("Engineering")
                .salary(75000).name("Alok")
                .build();

        System.out.println("Employee created: " + employee.name);
    }
}
