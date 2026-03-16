package org.example;

import java.util.List;

public interface BookModel {
    boolean isAvailable(String bookId);

    void borrowBook(String bookId);

    List<String> getAllBooks();
    void borrowBookByTitle(String title, String username);
}

