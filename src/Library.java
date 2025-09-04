/////////////////////////////// FILE HEADER //////////////////////////////////
//
// Title: methods created to help store data of a collection of book objects and update specific
/////////////////////////////// books
// if needed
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
import java.util.ArrayList;

/**
 * class which has the methods stores multiple book objects and manipulate the collection based on
 * the data of each book
 */
public class Library {
  private ArrayList<Book> books;

  /**
   * Constructor class to make a Library/ arraylist of books
   * 
   */
  public Library() {
    books = new ArrayList<Book>();
  }

  /**
   * method to add a book object into the arraylist
   * 
   * @param Book object
   */
  public void addBook(Book book) {
    books.add(book);
  }

  /**
   * method for removing a book by title from the library.
   * 
   * @return true if book is removed, false otherwise
   */
  public boolean removeBookByTitle(String title) {
    for (Book book : books) {
      if (book.getTitle().equals(title)) {
        books.remove(book);
        return true;
      }
    }
    return false;
  }

  /**
   * method to find all books by one author in the library/ arraylist
   * 
   * @return arraylist of all books made by one author
   */
  public ArrayList<Book> findBooksByAuthor(String author) {
    ArrayList<Book> booksByAuthor = new ArrayList<Book>();
    for (Book book : books) {
      if (book.getAuthor().equals(author)) {
        booksByAuthor.add(book);
      }
    }
    return booksByAuthor;
  }

  public int getTotalBooks() {
    return books.size();
  }

  /**
   * method for updating a title of a book from the library.
   * 
   * @return true if book is updated, false otherwise
   */
  public boolean updateBookTitle(String oldTitle, String newTitle) {
    for (Book book : books) {
      if (book.getTitle().equals(oldTitle)) {
        book.setTitle(newTitle);
        return true;
      }
    }
    return false;
  }

  /**
   * method for updating a author of a book from the library.
   * 
   * @return true if book is updated, false otherwise
   */
  public boolean updateBookAuthor(String title, String newAuthor) {
    for (Book book : books) {
      if (book.getTitle().equals(title)) {
        book.setAuthor(newAuthor);
        return true;
      }
    }
    return false;
  }

  /**
   * method to find all books in the library/ arraylist
   * 
   * @return arraylist of all books
   */
  public ArrayList<Book> getAllBooks() {
    ArrayList<Book> allBooks = new ArrayList<Book>();
    for (Book book : books) {
      allBooks.add(book);
    }
    return allBooks;
  }

  /**
   * method to print all books in the library/ arraylist
   * 
   */
  public void printAllBooks() {
    for (Book book : books) {
      System.out.println("Title: " + book.getTitle() + ", Author: " + book.getAuthor());
    }
  }
}

