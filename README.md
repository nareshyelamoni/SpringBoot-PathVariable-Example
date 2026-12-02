# Spring Boot PathVariable Example

## Project Overview

This project demonstrates how to use the `@PathVariable` annotation in Spring Boot with Spring MVC.

It explains how to capture values directly from URL paths, process them in a Controller, and display dynamic responses using JSP pages.

## Technologies Used

- Java
- Spring Boot
- Spring MVC
- JSP (JavaServer Pages)
- HTML
- Maven

## Features

- Handling HTTP GET requests.
- Receiving URL path values using `@PathVariable`.
- Processing client information in the Controller.
- Passing data from Controller to JSP using the `Model` interface.
- Displaying dynamic messages using JSP Expression Language (EL).

## Example URL

```text
http://localhost:8484/SubbuTechTalkApp/getInfo/Kishore/PythonFullStack
```

## Expected Output

```text
Hello Kishore I hope you are learning this PythonFullStack course
```

## Project Structure

```text
src/main/java/com/naresh/
    └── controller/
        └── PathController.java

src/main/webapp/view/
    └── home.jsp

src/main/resources/
    └── application.properties
```

## Concepts Learned

1. Spring MVC Architecture.
2. `@Controller` annotation.
3. `@GetMapping` annotation.
4. `@PathVariable` annotation.
5. HTTP GET requests.
6. Model interface.
7. Passing data from Controller to JSP.
8. JSP Expression Language.

## Author

**Naresh Yelamoni**

GitHub: [nareshyelamoni](https://github.com/nareshyelamoni)