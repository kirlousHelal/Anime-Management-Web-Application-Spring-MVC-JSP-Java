# Anime Management Web Application

A Java web application for managing anime, built using **Spring MVC** and **JSP**. The project demonstrates the implementation of a traditional Spring MVC web application with server-side rendering, form handling, validation, and RESTful APIs.

## Screenshots

### Home Page
![Home Anime](docs/screenshots/home-anime.png)

### Anime List
![Anime List](docs/screenshots/anime-list.png)

### Anime Details
![Anime Details](docs/screenshots/anime-details.png)

### Add Anime
![Add Anime](docs/screenshots/add-anime.png)

### Form Validation
![Validation Errors](docs/screenshots/validation-errors.png)

## Features

- **Spring MVC** for handling web requests and application flow.
- **JSP & JSTL** for server-side rendering and dynamic views.
- **Layered Architecture** separating Controllers and Services.
- **Anime Management** through web endpoints.
- **RESTful APIs** supporting CRUD operations.
- **Data Binding** for mapping form data to Java objects.
- **Bean Validation** for validating user input.
- **Centralized Exception Handling** using `@ControllerAdvice`.
- **Static Resource Handling** for CSS and images.

## Technologies Used

- **Java 27**
- **Spring Framework 7**
  - Spring MVC
- **JSP & JSTL**
- **Jakarta Servlet API**
- **Jakarta Bean Validation**
- **Hibernate Validator**
- **Maven**
- **Apache Tomcat 10**
- **Lombok**
- **HTML & CSS**

## Project Structure

The application follows a layered architecture:

```text
src
├── main
│   ├── java
│   │   └── org.example.web
│   │       ├── config
│   │       ├── controllers
│   │       ├── entity
│   │       ├── service
│   │       └── ...
│   └── webapp
│       ├── WEB-INF
│       │   └── views
│       ├── css
│       └── images
```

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

5. Start the application and open it in your browser:

```text
http://localhost:8080/mvc_task/
```

## Author

**Kirlous Helal**

- GitHub: [kirlousHelal](https://github.com/kirlousHelal)
