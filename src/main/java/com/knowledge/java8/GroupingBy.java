package com.knowledge.java8;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
// group by department
public class GroupingBy {
    private int id;
    private String name;
    private String dept;

    public GroupingBy(int id, String name, String dept) {
        this.id = id;
        this.name = name;
        this.dept = dept;
    }

    private void setId(int id) {
        this.id = id;
    }
    private void setName(String name) {
        this.name= name;
    }
    private void  setDept(String dept) {
        this.dept= dept;
    }

    // ✅ getters MUST be public
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getDept() {
        return dept;
    }

    @Override
    public String toString() {
        return "id=" + id + ", name=" + name;
    }

    public static void main(String[] args) {
        List<GroupingBy> groupingBys = List.of(new GroupingBy(2,"alok", "java"), new GroupingBy(3,"ramannkit", "java")
        , new GroupingBy(4,"alok", "python"), new GroupingBy(5,"alok", "react"), new GroupingBy(6,"john", "python"));

        Map<String, List<GroupingBy>> groupingBysMap = groupingBys.stream().collect(Collectors.groupingBy(GroupingBy:: getDept));
        System.out.println(groupingBysMap);

        List<GroupingBy> names = Arrays.asList(
            new GroupingBy(1, "Alice", "HR"),
            new GroupingBy(2, "Bob", "IT"),
            new GroupingBy(3, "Charlie", "HR"),
            new GroupingBy(4, "David", "Finance"),
            new GroupingBy(5, "Eve", "IT")
        );
        Map<String, List<GroupingBy>> groupedByDept = names.stream()
            .collect(Collectors.groupingBy(GroupingBy::getDept));

        System.out.println(groupedByDept);

    }
}
