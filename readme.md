# Quiz Master

A modern desktop-based quiz application built using **Java Swing**, **MySQL**, and **JDBC** with real-time scoring, category-based quizzes, timer system, and leaderboard tracking.

---

## Features

- User Registration & Login
- Multiple Quiz Categories
- 30-Second Timer per Question
- Real-Time Score Calculation
- Leaderboard System
- API-Based Dynamic Questions
- Modern Dark-Themed UI
- MySQL Database Integration using JDBC

---

# Tech Stack

## Frontend (UI)

- Java Swing
- AWT

## Backend

- Core Java
- OOP Concepts
- Collections Framework

## Database

- MySQL

## Database Connectivity

- JDBC (Java Database Connectivity)

## API Integration

- The Trivia API

---

# Database Tables

## users

Stores user credentials.

| Field    | Type    |
| -------- | ------- |
| id       | INT     |
| username | VARCHAR |
| email    | VARCHAR |
| password | VARCHAR |

---

## leaderboard

Stores quiz scores and attempts.

| Field     | Type      |
| --------- | --------- |
| id        | INT       |
| username  | VARCHAR   |
| category  | VARCHAR   |
| score     | INT       |
| played_at | TIMESTAMP |
