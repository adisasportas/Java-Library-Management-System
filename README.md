# Java Library Management System

A Java library management application with a graphical user interface (Java Swing).

The project demonstrates object-oriented programming, a layered architecture, service-based logic, lending workflows, a Maven project structure and unit testing.

## Features

- Add and manage books
- Add and manage library members
- Borrow and return books
- Several book types
- Track active loans
- A graphical interface that shows the library's information
- Sample data for demonstration and testing

## Book types

- Fiction
- Non-Fiction
- Reference

## Technologies

Java · Java Swing · Maven · JUnit · UML · Object-Oriented Programming · Design Patterns

## Architecture

The code is split into layers, each with its own responsibility:

| Layer | Package | What it does |
|---|---|---|
| Model | `library.model` | The domain entities: `Book`, `Member`, `Loan`, `LibrarySummary` |
| Service | `library.service` | The application logic. `LibraryManager` coordinates adding books and members, borrowing and returning. `BookFactory` creates the book types |
| Util | `library.util` | `BookStatus` and the observer classes that report when a book becomes available |
| GUI | `library.gui` | The Swing interface. It starts from the `LibrarySystem` main class |

`LibraryManager` is the central service of the application (Singleton-style).

![Class diagram](uml/UML_DIAGRAM.png)

The class diagram is in [`uml/UML_DIAGRAM.png`](uml/UML_DIAGRAM.png), and its source in [`uml/plantuml-class-diagram.mermaid`](uml/plantuml-class-diagram.mermaid).

## Project structure

```text
Library/
├── pom.xml
└── src/
    ├── main/java/library/
    │   ├── gui/
    │   ├── model/
    │   ├── service/
    │   ├── util/
    │   └── LibrarySystem.java
    └── test/java/library/
        ├── model/
        └── service/
```

## Run it

You need Java and Maven installed.

```bash
git clone https://github.com/adisasportas/Java-Library-Management-System.git
cd Java-Library-Management-System/Library
mvn clean install
```

Then run the `LibrarySystem` main class (`library.LibrarySystem`) from your IDE.

Run only the unit tests:

```bash
mvn test
```

## What the application can do

- Add books and members
- Borrow a book using a book ID and a member ID
- Return borrowed books
- Show and manage the data through the GUI

## What this project demonstrates

- Java OOP, inheritance and abstraction
- Separation of concerns and a service-layer architecture
- GUI development with Swing
- Maven project management
- Software modeling with UML
- Unit testing
- Library lending workflows

## Author

**Adi Sasportas**, a practical software engineer focused on Java and full-stack development.
