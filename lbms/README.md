# Java Library Management System

A comprehensive Java application demonstrating fundamental and advanced Java concepts through a practical library management system. This project implements all core Java concepts including classes, inheritance, polymorphism, lambdas, records, sealed classes, and modern Java 22/23 features in a working library management application.

# How to Run and What to Expect

## Prerequisites and Setup
- Java 17 or higher (required for sealed classes and pattern matching)
- Command line access (cmd or PowerShell)
- Navigate to project directory: `cd c:\Users\pagad\Desktop\lbms`

## Compilation Steps
Execute these commands in sequence:
```
cd src
javac -d ../build -cp . com/lbms/*.java com/lbms/exception/*.java com/lbms/model/*.java com/lbms/service/*.java
cd ..
```

## Application Execution and Expected Outputs

### TestDemo Application
**Command to run:**
```
java -cp build com.lbms.TestDemo
```

**What you will see:**
```
Test: John Doe
Member: Alice Smith [M001 - STUDENT]
```

**What this demonstrates:**
- LVTI (var keyword) usage
- Constructor chaining with this() and super()
- Method overloading
- Inheritance and polymorphism

### Interactive Library Management Application
**Command to run:**
```
java -cp build com.lbms.LibraryApp
```

**Initial output:**
```
=== Library Management System ===

Initializing sample data...
Sample data initialized!

=== Interactive Demo ===
1. Search books
2. Borrow book
3. View statistics
4. Exit

Enter choice (1-4):
```

### Interactive Menu Options and Expected Interactions

**Option 1 - Search Books:**
- Type: `1`
- System prompts: `Enter search query:`
- Example input: `Java`
- Sample output: `Found 2 books matching 'Java':`

**Option 2 - Borrow Book:**
- Type: `2`
- System prompts: `Member ID:` (enter: `M001`)
- System prompts: `Book ISBN:` (enter: `978-0134685991`)
- Sample output: `Book borrowed! Transaction: T001`

**Option 3 - View Statistics:**
- Type: `3`
- Sample output: `Total Books: 5, Available: 3, Borrowed: 2, Members: 3`

**Option 4 - Exit:**
- Type: `4`
- Output: `Thank you!`

# Fundamental Java Concepts Implementation

## Classes

**Implementation Location:** Person.java, Member.java, Book.java

**Contrast this() vs this.:**
- `this()` used in Person.java constructors for constructor chaining
- `this.` used throughout for field access disambiguation
- Example in Person.java: `this()` calls another constructor, `this.firstName` accesses instance field

**Method Overloading:**
- Person.java contains multiple constructor signatures
- Same method name with different parameters
- Demonstrates compile-time polymorphism

**Varargs:**
- LibraryService.addBooks(Book... books) method
- Allows variable number of Book parameters
- Internally treated as array for processing multiple books

**LVTI (Local Variable Type Inference):**
- TestDemo.java: `var person = new Person("John", "Doe");`
- LibraryApp.java: `var transaction = library.borrowBook(memberId, isbn);`
- Compiler infers types automatically, reducing verbosity

## Encapsulation

**Implementation:** All model classes (Person.java, Member.java, Book.java)
- Private fields with public getter/setter methods
- Example: `private String firstName` with `public String getFirstName()`
- Data hiding and controlled access to class internals

## Interfaces

**Implementation:** Searchable.java interface
- Generic interface with type parameter `<T>`
- Abstract method: `List<T> search(String query)`
- Default and static methods included
- LibraryService implements Searchable<Book>

## Inheritance

**Implementation:** Member extends Person

**Overriding and Polymorphism:**
- Member.toString() overrides Person.toString()
- Runtime polymorphism when Member treated as Person
- Virtual method dispatch demonstrated

**Contrast super() vs super.:**
- `super()` in Member constructor calls Parent constructor
- `super.toString()` in Member calls parent method implementation
- Constructor chaining vs method delegation

## Exceptions

**Checked Exceptions:**
- LibraryException.java extends Exception
- Must be declared in method signatures with `throws`
- Caught in LibraryApp.java with try-catch blocks

**Unchecked Exceptions:**
- BookNotFoundException.java extends RuntimeException
- No compilation requirement to handle
- Used for programming errors

## Enums

**Simple Enums:**
- BookStatus.java: AVAILABLE, BORROWED, RESERVED, DAMAGED
- MemberType.java: STUDENT, FACULTY, STAFF, VISITOR

**Enums with Methods:**
- MemberType includes getMaxDays() and getMaxBooks() methods
- Constructor and instance methods within enum

## Arrays

**Implementation:** Used internally in varargs and collections
- Book... books parameter converts to Book[] array
- ArrayList backed by arrays for dynamic sizing

## Java Core API Usage

**String Operations:**
- String concatenation and manipulation in toString() methods
- String comparison in search functionality

**StringBuilder:**
- Used in complex string building operations
- Performance optimization for multiple concatenations

**List/ArrayList:**
- Member.transactions field uses ArrayList<BookTransaction>
- LibraryService uses ArrayList for dynamic collections

**Date API:**
- LocalDate for person birth dates and book publication dates
- LocalDateTime for transaction timestamps and member registration

# Advanced Java Concepts Implementation

## Call-by-Value and Defensive Copying

**Implementation Location:** ISBN.java, Date handling in Person.java

**Defensive Copying:**
- ISBN.java returns copies of internal state to prevent modification
- Date objects copied in getters to prevent external mutation
- Collections returned as unmodifiable views where appropriate

**Call-by-Value Demonstration:**
- All Java parameter passing uses call-by-value
- Object references passed by value, not objects themselves
- Modifications to object state visible, reference reassignment not visible

## Interface Methods

**Implementation:** Searchable.java interface

**Private Methods:**
- `private static boolean isValidQuery(String query)` 
- Helper method for internal interface logic

**Default Methods:**
- `default List<T> searchIgnoreCase(String query)` 
- Provides common implementation for all implementing classes

**Static Methods:**
- `static <T> Predicate<T> createSearchPredicate(String query)`
- Utility method accessible without interface instance

## Records

**Implementation:** BookTransaction.java, LibraryStats.java

**BookTransaction Record:**
```java
public record BookTransaction(String transactionId, String memberId, 
                            String bookIsbn, LocalDateTime borrowDate, 
                            LocalDateTime dueDate, LocalDateTime returnDate, 
                            double fine) {
```

**Automatic Generation:**
- Constructor, getters, equals(), hashCode(), toString() methods
- Immutable by default
- Compact syntax for data carriers

## Custom Immutable Type

**Implementation:** ISBN.java

**Immutability Features:**
- All fields final
- No setter methods
- Defensive copying in methods
- Static factory method ISBN.of() instead of public constructor
- Proper equals() and hashCode() implementation

## Lambdas and Predicates

**Implementation:** LibraryService.java

**Lambda Expressions:**
```java
books.values().stream()
     .filter(book -> book.getTitle().toLowerCase().contains(query.toLowerCase()))
     .collect(Collectors.toList())
```

**Predicate Usage:**
```java
public List<Book> searchByPredicate(Predicate<Book> predicate) {
    return books.values().stream()
                .filter(predicate)
                .sorted(Book::compareTo)
                .collect(Collectors.toList());
}
```

**Final and Effectively Final:**
- Lambda variables must be final or effectively final
- Local variables captured in closures cannot be modified
- Demonstrated in search method implementations

**Method References:**
- `Book::compareTo` for sorting operations
- `System.out::println` for output operations
- Constructor references for object creation

## Switch Expressions

**Implementation:** LibraryApp.java, MemberType.java

**Pattern Matching (Java 17+):**
```java
String result = switch (choice) {
    case 1 -> {
        handleSearch();
        yield "Search completed";
    }
    case 2 -> {
        handleBorrow();
        yield "Borrow completed";
    }
    default -> "Invalid option";
};
```

**Enhanced Switch in Enums:**
- MemberType.getMaxDays() uses switch expressions
- Exhaustive case handling for enum values

## Sealed Classes and Interfaces

**Implementation:** BookType.java (sealed interface)

**Sealed Interface Definition:**
```java
public sealed interface BookType 
    permits Fiction, NonFiction, Reference {
    String getCategory();
}
```

**Permitted Subclasses:**
- Fiction.java implements BookType
- NonFiction.java implements BookType  
- Reference.java implements BookType

**Benefits:**
- Controlled inheritance hierarchy
- Exhaustive pattern matching in switch expressions
- Compiler guarantees complete case coverage

# Java 22 and 23 Features Implementation

## Pattern Matching for Switch (Java 21+)

**Implementation:** Enhanced switch expressions with pattern matching

**Code Example:**
```java
String processBookType(Object bookType) {
    return switch (bookType) {
        case Fiction f when f.hasRomance() -> "Romance Fiction";
        case Fiction f -> "General Fiction";
        case NonFiction nf -> "Educational: " + nf.getSubject();
        case null -> "No book type";
        default -> "Unknown type";
    };
}
```

**Benefits:**
- Type testing and casting in single operation
- Guard conditions with when clauses
- Null handling in switch expressions

## Record Patterns (Java 21+)

**Implementation:** Destructuring records in pattern matching

**Code Example:**
```java
String formatTransaction(BookTransaction transaction) {
    return switch (transaction) {
        case BookTransaction(var id, var member, var isbn, var borrow, null, null, var fine) 
            -> "Active: " + id + " by " + member;
        case BookTransaction(var id, var member, var isbn, var borrow, var due, var returned, var fine) 
            when fine > 0 -> "Returned with fine: $" + fine;
        case BookTransaction(var id, var member, _, _, _, var returned, _) 
            when returned != null -> "Completed: " + id;
        default -> "Unknown transaction state";
    };
}
```

## String Templates (Java 21+ Preview)

**Implementation:** Enhanced string interpolation

**Code Example:**
```java
String memberSummary = STR."""
    Member Details:
    Name: \{member.getFirstName()} \{member.getLastName()}
    ID: \{member.getMemberId()}
    Type: \{member.getMemberType()}
    Active Transactions: \{member.getActiveTransactionCount()}
    """;
```

## Compilation and Runtime Requirements for Java 22/23 Features

**Compilation Commands:**
```bash
# For Java 22/23 preview features
javac --enable-preview --source 22 -d ../build -cp . com/lbms/*.java
java --enable-preview -cp build com.lbms.LibraryApp
```

**Required JVM Flags:**
- `--enable-preview` for preview features
- `--source 22` for Java 22 specific syntax
- Modern JDK 22+ installation required

# Collections and Generics Usage

**Generic Type Parameters:**
- Searchable<T> interface demonstrates bounded generics
- Type-safe collections throughout application
- Wildcard usage in method parameters

**Collections Framework Integration:**
- HashMap<String, Book> for O(1) book lookups
- ArrayList<BookTransaction> for transaction history
- Stream API integration for functional operations

# Complete Feature Coverage Summary

**All Fundamental Concepts Covered:**
- Classes with this() vs this. demonstration
- Method overloading in constructors and service methods  
- Varargs in LibraryService.addBooks()
- LVTI with var keyword throughout codebase
- Complete encapsulation with private fields and public accessors
- Interface implementation with Searchable<T>
- Inheritance with Member extending Person
- Method overriding and polymorphism demonstrations
- super() vs super. usage in inheritance chain
- Both checked and unchecked exception handling
- Enums with and without methods
- Array usage in varargs and internal collections
- Extensive Java Core API usage (String, StringBuilder, Collections, Date API)

**All Advanced Concepts Implemented:**
- Call-by-value semantics and defensive copying patterns
- Private, default, and static interface methods in Searchable
- Records for immutable data structures
- Custom immutable ISBN class with factory methods
- Lambda expressions with Predicate functional interface
- Final and effectively final variable handling in closures
- Method references for clean functional code
- Modern switch expressions with pattern matching
- Sealed interfaces restricting inheritance hierarchy

**Java 22/23 Modern Features:**
- Enhanced pattern matching in switch expressions
- Record pattern destructuring
- String template expressions for readable formatting
- Preview feature compilation and execution setup

# Project Structure

```
src/
├── com/lbms/
│   ├── TestDemo.java           # Simple demonstration of core concepts
│   └── LibraryApp.java         # Interactive application with menu system
├── com/lbms/model/
│   ├── Person.java             # Base class with encapsulation
│   ├── Member.java             # Inheritance and polymorphism
│   ├── Book.java               # Core entity with business logic
│   ├── ISBN.java               # Immutable class with factory methods
│   ├── BookStatus.java         # Simple enum
│   ├── BookType.java           # Sealed interface
│   ├── MemberType.java         # Enum with methods
│   ├── BookTransaction.java    # Record class
│   ├── LibraryStats.java       # Record for data transfer
│   └── Searchable.java         # Generic interface with default methods
├── com/lbms/service/
│   └── LibraryService.java     # Business logic with functional programming
└── com/lbms/exception/
    ├── LibraryException.java   # Checked exception
    └── BookNotFoundException.java # Unchecked exception
```

The application demonstrates a complete Java ecosystem with proper separation of concerns, clean architecture, and modern coding practices. Each component serves both functional and educational purposes, showcasing how different Java concepts work together in a real-world application scenario.