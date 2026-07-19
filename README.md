# 🎬 Cinema Ticket Booking System

A console-based Java application that simulates a simple cinema ticket booking system. The project allows users to manage seat reservations for multiple movies while demonstrating the use of Java fundamentals such as arrays, methods, loops, conditional statements, and user input.

> **Assignment:** Java Cinema Ticket Booking System

---

## 📌 Features

- Display cinema seating for all movies.
- Book a seat for a selected movie.
- Cancel an existing booking.
- Display all available movies.
- Show the number of available and booked seats for each movie.
- Validate user input for seat numbers and movie names.
- Display an **"Almost Full"** message when occupancy exceeds 80%.
- Exit the application with a goodbye message.

---

## ⭐ Bonus Features Implemented

This project includes all bonus requirements from the assignment:

- ✅ Dynamic number of rows.
- ✅ Dynamic number of columns.
- ✅ Dynamic number of movies.
- ✅ User enters movie names.
- ✅ "Almost Full" notification when occupancy exceeds 80%.

---

## 🛠️ Technologies

- Java
- IntelliJ IDEA
- Java Scanner
- Console Application

---

## 📚 Java Concepts Used

- Methods (Functions)
- One-dimensional Arrays
- Three-dimensional Arrays
- Loops (`for`, `while`)
- Conditional Statements (`if`, `switch`)
- Input Validation
- String Handling
- Object-Oriented Programming basics

---

## 📂 Project Structure

```
Main.java
│
├── showAllMovies()
├── displaySeats()
├── availableAndBookedSeats()
├── validateSeatNumber()
├── validateMovieName()
├── validateSeatEmpty()
├── validateSeatNotEmpty()
├── numberOfMovie()
└── main()
```

---

## 🎮 Menu

```
1. Display Seats
2. Book Seat
3. Cancel Booking
4. Show All Movies
5. Show Number of Available and Booked Seats
0. Exit
```

---

## 💺 Seat Representation

Each movie has its own seating layout.

| Symbol | Meaning |
|--------|---------|
| O | Available Seat |
| X | Booked Seat |

Example:

```
  1 2 3 4 5 6
1 O O O O O O
2 O X O O O O
3 O O O O O O
4 O O O X O O
5 O O O O O O
```

---

## ✔ Input Validation

The application validates:

- Seat row number.
- Seat column number.
- Movie name.
- Booking only available seats.
- Cancelling only booked seats.

Invalid inputs are handled with appropriate error messages.

---

## 🚀 How to Run

1. Clone the repository

```bash
git clone https://github.com/YOUR_USERNAME/YOUR_REPOSITORY.git
```

2. Open the project in IntelliJ IDEA.

3. Compile and run `Main.java`.

---

## 📷 Sample Workflow

```
Enter number of rows:
5

Enter number of columns:
6

Enter number of movies:
3

Enter movie names:
Avatar
Minecraft
Superman
```

Menu:

```
1. Display Seats
2. Book Seat
3. Cancel Booking
4. Show All Movies
5. Show Statistics
0. Exit
```

Book a seat:

```
Movie:
Avatar

Seat:
23

Seat book done
```

Display seats:

```
Movie 1

  1 2 3 4 5 6
1 O O O O O O
2 O O X O O O
3 O O O O O O
4 O O O O O O
5 O O O O O O
```

---

## 📈 Future Improvements

- Display movie names instead of movie numbers.
- Save bookings to a file or database.
- Search for available seats.
- Book multiple seats at once.
- Add ticket pricing.
- Generate booking receipts.
- Create a graphical user interface (JavaFX/Swing).

---

## 👨‍💻 Author

**Youssef Benyamine**

Faculty of Engineering, Alexandria University

Open Source Applications Developer Trainee | Java Learner

---

## 📝 Notes

This project was developed as part of a Java programming assignment to practice problem solving and core Java concepts, including arrays, methods, loops, conditional statements, and input validation. In addition to the required functionality, all bonus features specified in the assignment were implemented.