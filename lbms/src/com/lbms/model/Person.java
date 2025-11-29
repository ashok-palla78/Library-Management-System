package com.lbms.model;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Base class demonstrating inheritance, this() vs this., and basic OOP principles
 */
public class Person {
    private String firstName;
    private String lastName;
    private String email;
    private LocalDate dateOfBirth;
    
    // Default constructor
    public Person() {
        this("Unknown", "Unknown"); // this() - calling another constructor
    }
    
    // Constructor with name only
    public Person(String firstName, String lastName) {
        this(firstName, lastName, null, null); // Constructor chaining with this()
    }
    
    // Full constructor
    public Person(String firstName, String lastName, String email, LocalDate dateOfBirth) {
        this.firstName = firstName;     // this. - referring to instance field
        this.lastName = lastName;       // this. - referring to instance field
        this.email = email;             // this. - referring to instance field  
        this.dateOfBirth = dateOfBirth; // this. - referring to instance field
    }
    
    // Copy constructor demonstrating defensive copying
    public Person(Person other) {
        this(other.firstName, other.lastName, other.email, other.dateOfBirth);
    }
    
    // Getters demonstrating this. usage
    public String getFirstName() {
        return this.firstName; // this. is optional but explicit
    }
    
    public String getLastName() {
        return lastName; // this. is implied
    }
    
    public String getEmail() {
        return this.email;
    }
    
    public LocalDate getDateOfBirth() {
        return this.dateOfBirth; // Defensive copying for mutable objects would be done here
    }
    
    // Setters demonstrating this. necessity when parameter names match field names
    public void setFirstName(String firstName) {
        this.firstName = firstName; // this. required to distinguish from parameter
    }
    
    public void setLastName(String lastName) {
        this.lastName = lastName; // this. required
    }
    
    public void setEmail(String email) {
        this.email = email; // this. required
    }
    
    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth; // this. required
    }
    
    // Method demonstrating method overloading
    public String getFullName() {
        return getFullName(false);
    }
    
    public String getFullName(boolean lastNameFirst) {
        if (lastNameFirst) {
            return this.lastName + ", " + this.firstName;
        }
        return this.firstName + " " + this.lastName;
    }
    
    public String getFullName(String separator) {
        return this.firstName + separator + this.lastName;
    }
    
    // Method that can be overridden
    public String getDisplayName() {
        return getFullName();
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        Person person = (Person) obj;
        return Objects.equals(firstName, person.firstName) &&
               Objects.equals(lastName, person.lastName) &&
               Objects.equals(email, person.email) &&
               Objects.equals(dateOfBirth, person.dateOfBirth);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(firstName, lastName, email, dateOfBirth);
    }
    
    @Override
    public String toString() {
        return "Person{" +
               "firstName='" + firstName + '\'' +
               ", lastName='" + lastName + '\'' +
               ", email='" + email + '\'' +
               ", dateOfBirth=" + dateOfBirth +
               '}';
    }
}