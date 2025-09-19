package com.mycompany.booktest;
class Library {
    String bookName;
    String authorName;
    int quantity;

    Library(String bookName, String authorName, int quantity) {
        this.bookName = bookName;
        this.authorName = authorName;
        this.quantity = quantity;
    }

    void issueBook() {
        if (quantity > 0) {
            quantity--;
            System.out.println(bookName + " issued. Remaining: " + quantity);
        } else {
            System.out.println(bookName + " is not available.");
        }
    }

    void returnBook() {
        quantity++;
        System.out.println(bookName + " returned. Total: " + quantity);
    }

    void display() {
        System.out.println("Book: " + bookName + ", Author: " + authorName + ", Quantity: " + quantity);
    }
}

public class BookTest {
    public static void main(String[] args) {
        Library b1 = new Library("Java Basics", "James Gosling", 3);
        Library b2 = new Library("C Programming", "Dennis Ritchie", 2);
        Library b3 = new Library("Python", "Guido van Rossum", 1);

        b1.display();
        b1.issueBook();
        b1.returnBook();
        b2.display();
        b3.display();
    }
}
