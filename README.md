# Library Management System

A simple Console-Based Library Management System built using Java and Object-Oriented Programming (OOP) concepts.

## Features

* Add Books
* Display All Books
* Issue Books
* Return Books
* Check Book Availability
* Handle Invalid Book IDs

## Technologies Used

* Java
* OOP Concepts

  * Classes & Objects
  * Constructors
  * Encapsulation
  * Arrays
  * Methods

## Project Structure

```text
Library-Management-System/
│
├── src/
│   ├── Book.java
│   ├── Library.java
│   └── LibraryManagementSystem.java
│
├── README.md
└── .gitignore
```

## Classes

### Book

Represents a book in the library.

#### Attributes

* bookId
* title
* author
* isAvailable

#### Methods

* getBookId()
* getAvailable()
* setAvailable()
* displayDetails()

### Library

Manages all library operations.

#### Methods

* addBook(Book book)
* displayBooks()
* issueBook(int id)
* returnBook(int id)

### LibraryManagementSystem

Driver class that demonstrates all functionalities.

## Sample Output

```text
Book Added Successfully
Book Added Successfully

101 | Java | James | Available: true
102 | OOP | Robert | Available: true

Book Issued Successfully

101 | Java | James | Available: false
102 | OOP | Robert | Available: true

Already Issued

Book Returned Successfully

101 | Java | James | Available: true
102 | OOP | Robert | Available: true

Book Not Found
```

## OOP Concepts Implemented

### Encapsulation

Book data is managed through getter and setter methods.

### Constructor

Used to initialize book objects.

### Object Composition

Library contains multiple Book objects.

### Array-Based Storage

Books are stored using a fixed-size array.

## Future Enhancements

* Search Book by ID
* Delete Book
* Update Book Details
* Count Available Books
* Count Issued Books
* Dynamic Storage using ArrayList
* File Handling for Data Persistence
* Database Integration using MySQL
* GUI using Java Swing/JavaFX

## Learning Outcome

This project helps in understanding:

* Java Fundamentals
* OOP Design
* Array Manipulation
* Object Management
* Real-World Project Structure

## Author

Ramya Vengaladasu

Java Full Stack Developer Journey 🚀
