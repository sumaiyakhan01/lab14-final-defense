# Library Management System

## Project Overview
A Java-based Library Management System developed for HITMS SEC321L Lab 14.

## Features
- Add books
- Issue books
- Return books
- Check available copies
- Generate overdue notifications using LocalDate
- Handle unavailable book exceptions

## Technologies
- Java
- Maven
- JUnit 5
- Git and GitHub

## Run Project
Build: mvn clean install

Test: mvn test

Run: java -cp target/classes com.hitms.lms.Main

## Testing
The project includes 7 JUnit test cases.

## Note
Book records are stored in memory and reset when the application restarts.
