# Anime Management Web Application

A Java web application for managing anime, built using **Spring MVC** and **JSP**.

## Screenshots

<table>
  <tr>
    <th>Home Page</th>
    <th>Anime List</th>
  </tr>
  <tr>
    <td><img src="docs/screenshots/home-anime.png" width="400"></td>
    <td><img src="docs/screenshots/anime-list.png" width="400"></td>
  </tr>
  <tr>
    <th>Anime Details</th>
    <th>Add Anime</th>
  </tr>
  <tr>
    <td><img src="docs/screenshots/anime-details.png" width="400"></td>
    <td><img src="docs/screenshots/add-anime.png" width="400"></td>
  </tr>
  <tr>
    <th colspan="2">Form Validation</th>
  </tr>
  <tr>
    <td colspan="2" align="center">
      <img src="docs/screenshots/validation-errors.png" width="400">
    </td>
  </tr>
</table>

## Features

- **Spring MVC** for handling HTTP requests and application flow.
- **JSP & JSTL** for dynamic server-side rendering.
- **Layered Architecture** separating Controllers and Services.
- **Anime Management** through web endpoints.
- **RESTful APIs** supporting CRUD operations (GET, POST, PUT, PATCH, DELETE).
- **Data Binding** for mapping submitted form data to Java objects.
- **Bean Validation** for validating user input.
- **Centralized Exception Handling** using `@ControllerAdvice`.
- **Static Resource Handling** for CSS and images.

## Technologies Used

- **Java 27**
- **Spring Framework 7**
- **Spring MVC**
- **JSP & JSTL**
- **Jakarta Servlet API**
- **Jakarta Bean Validation**
- **Hibernate Validator**
- **Maven**
- **Apache Tomcat 10.1**
- **Lombok**
- **HTML & CSS**

## Getting Started

### Prerequisites

- JDK 27
- Maven
- Apache Tomcat 10.1.x

### Installation

1. Clone the repository:

```bash
git clone https://github.com/kirlousHelal/Anime-Management-Web-Application-Spring-MVC-JSP-Java.git
```

2. Navigate to the project directory:

```bash
cd Anime-Management-Web-Application-Spring-MVC-JSP-Java
```

3. Build the project:

```bash
mvn clean package
```

4. Deploy the generated WAR file to **Apache Tomcat 10.1.x**.

5. Open the application:

```text
http://localhost:8080/mvc_task/
```

## Author

**Kirlous Helal**

- GitHub: [kirlousHelal](https://github.com/kirlousHelal)
