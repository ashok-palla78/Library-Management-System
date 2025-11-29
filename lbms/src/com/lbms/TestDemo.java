package com.lbms;

import com.lbms.model.*;

// Minimal test demo - 10 lines
public class TestDemo {
    public static void main(String[] args) {
        var person = new Person("John", "Doe"); // LVTI & this() constructor
        System.out.println("Test: " + person.getFullName()); // Method overloading
        var member = new Member("M001", "Alice", "Smith", MemberType.STUDENT); // Inheritance
        System.out.println("Member: " + member.getDisplayName()); // Polymorphism
    }
}