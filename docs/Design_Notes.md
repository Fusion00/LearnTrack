# Design Notes - LearnTrack

## Architecture Overview
LearnTrack follows a layered architecture pattern:

Presentation Layer (Main.java)
↓
Service Layer (Business Logic)
↓
Repository Layer (Data Access)
↓
Entity Layer (Data Models)

## Why ArrayList Instead of Array?

### Arrays - Fixed Size
```java
Student[] students = new Student[10]; // Fixed at 10
// Problem: What if we need 11 students?
```

### ArrayList - Dynamic Size
```java
ArrayList<Student> students = new ArrayList<>(); // Grows automatically
students.add(student1);
students.add(student2);
// Can add as many as needed!
```

**Benefits of ArrayList:**
1. **Dynamic sizing** - Automatically grows/shrinks
2. **Built-in methods** - add(), remove(), contains(), etc.
3. **Type safety** - With generics: `ArrayList<Student>`
4. **No null gaps** - Arrays can have empty slots
5. **Easier iteration** - Works with enhanced for loops

## Static Members Usage

### Static Variables
Used for ID generation in `IdGenerator.java`:
```java
private static int studentIdCounter = 1000;
```

**Why static?**
- Shared across all instances
- Maintains count across entire application
- No need to create IdGenerator object

### Static Methods
```java
public static int getNextStudentId() {
    return ++studentIdCounter;
}
```

**Why static?**
- Utility function doesn't need object state
- Called directly: `IdGenerator.getNextStudentId()`
- Makes sense for helper/utility classes

## Inheritance Benefits

### Base Class: Person
```java
public class Person {
    private int id;
    private String firstName;
    private String lastName;
    private String email;
}
```

### Child Class: Student extends Person
```java
public class Student extends Person {
    private String batch;
    private boolean active;
}
```

**What We Gained:**
1. **Code Reuse** - Student inherits all Person fields
2. **DRY Principle** - Don't repeat firstName, lastName, etc.
3. **Logical Hierarchy** - Student IS-A Person (makes sense)
4. **Polymorphism** - Can treat Student as Person when needed
5. **Extensibility** - Easy to add Trainer, Admin later

### Method Overriding (Polymorphism)
```java
// In Person class
public String getDisplayName() {
    return firstName + " " + lastName;
}

// In Student class - Overridden
@Override
public String getDisplayName() {
    return super.getDisplayName() + " (Batch: " + batch + ")";
}
```

**Benefit:** Same method name, different behavior based on object type.

## Exception Handling Strategy

### Custom Exceptions
- `EntityNotFoundException` - When Student/Course not found
- `InvalidInputException` - For validation errors

### Try-Catch Placement
```java
// In Service Layer - Throw exceptions
public Student findStudentById(int id) throws EntityNotFoundException {
    // Business logic
}

// In Main (UI Layer) - Catch exceptions
try {
    Student student = studentService.findStudentById(id);
} catch (EntityNotFoundException e) {
    System.out.println("✗ " + e.getMessage());
}
```

**Why?**
- Service focuses on business logic
- Main handles user-friendly messages
- Separation of concerns

## Design Patterns Used

### Repository Pattern
Abstracts data access logic:
- `StudentRepository` - Manages student data
- `CourseRepository` - Manages course data
- Easy to change storage (file, database) later

### Service Layer Pattern
Contains business logic:
- Validation
- Business rules
- Orchestrates repository calls

### Separation of Concerns
- **Entity** - Data structure only
- **Repository** - Data storage/retrieval
- **Service** - Business logic
- **Main** - User interface

This makes code:
- Easy to test
- Easy to maintain
- Easy to extend

## Encapsulation
All entity fields are `private` with `public` getters/setters:
```java
private String firstName; // Private - can't be accessed directly

public String getFirstName() { // Public getter
    return firstName;
}

public void setFirstName(String firstName) { // Public setter
    this.firstName = firstName;
}
```

**Benefits:**
- Control access to data
- Can add validation in setters
- Can change internal representation later