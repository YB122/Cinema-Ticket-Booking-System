package org.example;
import java.util.*;

public class Main {

  static void showAllMovies(String[] moviesName){
    for (int i = 0; i < moviesName.length; i++) {
      System.out.println((i+1)+". "+moviesName[i]);
    }
  }

  static void displaySeats(char[][][] seats){
    for (int i = 0; i < seats[0][0].length; i++) {
      System.out.println("for movie number "+(i+1)+": ");
      System.out.print("  ");
      for (int j = 0; j < seats[0].length; j++) {
        System.out.print((j+1) + " ");
      }
      System.out.println();
      for (int j = 0; j < seats.length; j++) {
        System.out.print((j+1) + " ");
        for (int k = 0; k < seats[j].length; k++) {
          System.out.print(seats[j][k][i] + " ");
        }
        System.out.println();
      }
      System.out.println();
    }
  }

  static void availableAndBookedSeats(char[][][] seats, int seatsNumber){
    int availableSeats = 0;
    for (int i = 0; i < seats[0][0].length; i++) {
      availableSeats = 0;
      System.out.println("for movie number "+(i+1)+": ");
      for (int j = 0; j < seats.length; j++) {
        for (int k = 0; k < seats[j].length; k++) {
          if(seats[j][k][i] == 'O')
            availableSeats++;
        }
      }
      System.out.println("available seats for movie number "+(i+1)+": "+availableSeats+" seats");
      System.out.println("booked seats for movie number "+(i+1)+": "+(seatsNumber-availableSeats)+" seats");
      int bookedSeats = seatsNumber - availableSeats;
      double occupancy = (bookedSeats * 100.0) / seatsNumber;
      if (occupancy >= 80) {
        System.out.println("Almost Full");
      }
    }
    System.out.println();
  }

  static boolean validateSeatNumber(int seatNumber, int row, int column){
    if((seatNumber % 10) > column || (seatNumber % 10) <= 0){
      System.out.println("Invalid column. Enter a value between 1 and " + column);
      return false;
    }
    if((seatNumber / 10) > row || (seatNumber /10) <= 0){
      System.out.println("Invalid row. Enter a value between 1 and " + row);
      return false;
    }
    return true;
  }

  static boolean validateMovieName(String movieName, String[] moviesNames){
    for (int i = 0; i < moviesNames.length; i++) {
      if(moviesNames[i].equalsIgnoreCase(movieName))
        return true;
    }
    System.out.println(movieName + " not include in the cinema");
    return false;
  }

  static boolean validateSeatEmpty(char[][][] seats, int seatNumber, String movieName, String[] moviesNames){
    int indexOfMovie = numberOfMovie(movieName, moviesNames);
    int row  = seatNumber / 10;
    int column = seatNumber % 10;
    if(seats[row-1][column-1][indexOfMovie] == 'O')
      return true;
    else {
      System.out.println("Seat is already booked.");
      return false;
    }
  }

  static boolean validateSeatNotEmpty(char[][][] seats, int seatNumber, String movieName, String[] moviesNames){
    int indexOfMovie = numberOfMovie(movieName, moviesNames);
    int row  = seatNumber / 10;
    int column = seatNumber % 10;
    if(seats[row-1][column-1][indexOfMovie] == 'X')
      return true;
    else {
      System.out.println("Seat is already available.");
      return false;
    }
  }

  static int numberOfMovie(String movieName, String[] moviesName){
    for (int i = 0; i < moviesName.length; i++) {
      if(moviesName[i].equalsIgnoreCase(movieName)){
        return i;
      }
    }
    return -1;
  }

  public static void main(String[] args) {

    String movie = "";
    int seatNumber;
    Scanner scanner = new Scanner(System.in);
    System.out.println("Enter number of row of cinema: ");
    int row = scanner.nextInt();
    System.out.println("Enter number of column of cinema: ");
    int column = scanner.nextInt();
    System.out.println("Enter number of movies: ");
    int moviesNumber = scanner.nextInt();
    char[][][] seats = new char[row][column][moviesNumber];
    String[] movieNames = new String[moviesNumber];
    int seatsNumber = row * column;
    byte condition;
    boolean flag = true;

    for (int i = 0; i < seats.length; i++) {
      for (int j = 0; j < seats[i].length; j++) {
        for (int k = 0; k < seats[i][j].length; k++) {
          seats[i][j][k] = 'O';
        }
      }
    }

    scanner.nextLine();

    for (int i = 0; i < movieNames.length; i++) {
      System.out.println("Enter name of movie number " + (i + 1) + ": ");
      movieNames[i] = scanner.nextLine();
    }

    while (flag){
      System.out.println("1. Display Seats");
      System.out.println("2. Book Seat");
      System.out.println("3. Cancel Booking");
      System.out.println("4. Show all movies.");
      System.out.println("5. Show number of available and booked seats");
      System.out.println("0. Exit");
      condition = scanner.nextByte();
      switch (condition){
        case 1:
          displaySeats(seats);
          break;
        case 2:
          scanner.nextLine();
          System.out.println("Enter name of movie that you want book and seat number: ");
          movie = scanner.nextLine();
          seatNumber = scanner.nextInt();
          if(validateMovieName(movie, movieNames) && validateSeatNumber(seatNumber, row,column) && validateSeatEmpty(seats, seatNumber, movie, movieNames)){
            int indexOfMovie = numberOfMovie(movie, movieNames);
            seats[(seatNumber/10)-1][(seatNumber%10)-1][indexOfMovie] = 'X';
            System.out.println("Seat book done");
          }else{
            System.out.println("Enter input again ...");
          }
          seatNumber = 0;
          movie = "";
          break;
        case 3:
          scanner.nextLine();
          System.out.println("Enter name of movie that you want cancel and seat number: ");
          movie = scanner.nextLine();
          seatNumber = scanner.nextInt();
          if(validateMovieName(movie, movieNames) && validateSeatNumber(seatNumber, row,column) && validateSeatNotEmpty(seats, seatNumber, movie, movieNames)){
            int indexOfMovie = numberOfMovie(movie, movieNames);
            seats[(seatNumber/10)-1][(seatNumber%10)-1][indexOfMovie] = 'O';
            System.out.println("Seat cancel done");
          }else{
            System.out.println("Enter input again ...");
          }
          seatNumber = 0;
          movie = "";
          break;
        case 4:
          showAllMovies(movieNames);
          break;
        case 5:
          availableAndBookedSeats(seats, seatsNumber);
          break;
        case 0:
          System.out.println("Thank you for using Cinema Booking System.");
          System.out.println("Goodbye!");
          flag = false;
          break;
        default:
          System.out.println("Please enter condition between 0 to 5 only");
          break;
      }
    }

  }
}
