# Quiz Platform

A small quiz website I built with Spring Boot, Spring Security and Thymeleaf. Admins manage the questions, and users take the quiz and see their score.

## What you can do

**As an admin**
- See every question with its correct answer
- Add, edit and delete questions

**As a user**
- Pick one answer for each question
- Submit and get your score

Anyone can register and log in.

## Screenshots

The data shown here is sample data.

### Log in and register
<img width="945" height="374" alt="image" src="https://github.com/user-attachments/assets/791ec975-6448-4b88-9548-795b08e9fb0b" />
<img width="401" height="364" alt="image" src="https://github.com/user-attachments/assets/356a2cfc-446e-4162-8929-8a56918cae89" />


### Admin
<img width="374" height="349" alt="image" src="https://github.com/user-attachments/assets/e74fb161-9479-488e-a053-1e89d5fd2df9" />
<img width="380" height="265" alt="image" src="https://github.com/user-attachments/assets/08ae9a49-9fac-459b-8e30-b2ef4554ceeb" />
<img width="346" height="350" alt="image" src="https://github.com/user-attachments/assets/d0155330-8c3b-4f09-a794-152add1039f1" />


### User
<img width="348" height="236" alt="image" src="https://github.com/user-attachments/assets/66145176-88ad-4064-bbf0-2cf43da1a18b" />
<img width="224" height="162" alt="image" src="https://github.com/user-attachments/assets/7c681566-5392-413c-9ac9-5953d71cfafe" />


## Built with

Java, Spring Boot, Spring Security, Thymeleaf, Maven and plain CSS.

## Running it

You need Java 17 or newer and Maven.

```bash
mvn spring-boot:run
```

Then open http://localhost:8080, register an account and log in. Choose the Admin role if you want to add questions.

## How it's organised

```
src/main/java/com/app/finalproject
├── controller   handles the page requests
├── model        User and Question
├── service      stores users and questions
└── webconfig    security rules

src/main/resources
├── templates    the HTML pages
└── static/css   the stylesheet
```

## Good to know

- Everything is stored in memory, so users and questions disappear when the app restarts.
- Anyone can pick the Admin role when registering. That's fine for a learning project, but not for a real site.

---

Made by Pranav Arun
