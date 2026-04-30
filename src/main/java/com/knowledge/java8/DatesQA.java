package com.knowledge.java8;

import java.time.LocalDate;

public class DatesQA {
    public static void main(String[] args) {
        String date = "1998-06-02";
        LocalDate dob = LocalDate.parse(date);

        LocalDate todayDate = LocalDate.now();

        LocalDate totalAge = todayDate.minusYears(dob.getYear()).minusMonths(dob.getMonthValue()).minusDays(dob.getDayOfMonth());
        System.out.println("Total Age is: " + totalAge.getYear() + " Years " + totalAge.getMonthValue() + " Months " + totalAge.getDayOfMonth() + " Days");
    }
}
