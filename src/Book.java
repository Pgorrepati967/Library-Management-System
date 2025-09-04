/////////////////////////////// FILE HEADER //////////////////////////////////
//
// Title: methods created to create data of a certain book and update the book as needed
// Course: CS 300 Fall 2024
//
// Author: Praneeth Gorrepati
// Email: pgorrepati@wisc.edu
// Lecturer: Blerina Gkotse
//
//////////////////////// ASSISTANCE/HELP CITATIONS ////////////////////////////
//
// Persons: none
// Online Sources: docs.oracle.com to check to find certain methods
//
///////////////////////////////////////////////////////////////////////////////
/**
 * class which has the methods to create and store a book and update any new information
 */
public class Book {
  private String title;
  private String author;
  private int yearOfPublication;
  private String publisher;
  private int numberOfPages;

  /**
   * Constructor class to make a book object
   * 
   */
  public Book(String title, String author, int yearOfPublication, String publisher,
      int numberOfPages) {
    if (yearOfPublication < 0 || yearOfPublication > 2024) {
      throw new IllegalArgumentException(
          "The year of Publication should not be negative or above the current year");
    }
    if (numberOfPages < 0) {
      throw new IllegalArgumentException("The number of Pages should not be negative");
    }
    this.title = title;
    this.author = author;
    this.yearOfPublication = yearOfPublication;
    this.publisher = publisher;
    this.numberOfPages = numberOfPages;
  }

  /**
   * accessor method to return the title of the book.
   * 
   * @return title variable
   */
  public String getTitle() {
    return title;
  }

  /**
   * set method to update the title of the book.
   * 
   * @param String title
   */
  public void setTitle(String title) {
    this.title = title;
  }

  /**
   * accessor method to return the author of the book.
   * 
   * @return author variable
   */
  public String getAuthor() {
    return author;
  }

  /**
   * set method to update the author of the book.
   * 
   * @param String author
   */
  public void setAuthor(String author) {
    this.author = author;
  }

  /**
   * accessor method to return the year of publication of the book.
   * 
   * @return yearOfPublication variable
   */
  public int getYearOfPublication() {
    return yearOfPublication;
  }

  /**
   * set method to update the year of publication of the book.
   * 
   * @param int yearOfPublication
   */
  public void setYearOfPublication(int yearOfPublication) {
    if (yearOfPublication < 0 || yearOfPublication > 2024) {
      throw new IllegalArgumentException(
          "The year of Publication should not be negative or above the current year");
    }
    this.yearOfPublication = yearOfPublication;
  }

  /**
   * accessor method to return the publisher of the book.
   * 
   * @return publisher variable
   */
  public String getPublisher() {
    return publisher;
  }

  /**
   * set method to update the publisher of the book.
   * 
   * @param String publisher
   */
  public void setPublisher(String publisher) {
    this.publisher = publisher;
  }

  /**
   * accessor method to return the number of pages of the book.
   * 
   * @return numberOfPages variable
   */
  public int getNumberOfPages() {
    return numberOfPages;
  }

  /**
   * set method to update the number of pages of the book.
   * 
   * @param int numberOfPages
   */
  public void setNumberOfPages(int numberOfPages) {
    if (numberOfPages < 0) {
      throw new IllegalArgumentException("The number of Pages should not be negative");
    }
    this.numberOfPages = numberOfPages;
  }
}
