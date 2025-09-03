package org.example;

public class Reader {
    final Book theBook;

    public Reader(Book theBook) {
        this.theBook = theBook;
    }

    public void read() {
        System.out.println("Reading: " + theBook.getTitle());
    }
}
