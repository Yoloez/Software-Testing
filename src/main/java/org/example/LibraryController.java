package org.example;

public class LibraryController {
    private final BookModel bookModel;
    private final NotificationService notificationService;
    public LibraryController(BookModel bookModel, NotificationService notificationService) {
        this.bookModel = bookModel;
        this.notificationService = notificationService;
    }
    public boolean checkAvailability(String bookId) {
        return bookModel.isAvailable(bookId);
    }

    public void borrowBookById(String bookId) {
        if (bookModel.isAvailable(bookId)) {
            bookModel.borrowBook(bookId);
        } else {
            System.out.println("Buku sedang dipinjam oleh orang lain.");
        }
    }
    public void borrowBookWithNotification(String title, String username) {
        bookModel.getAllBooks();
        bookModel.borrowBookByTitle(title, username);
        notificationService.sendNotification(username, title);
    }
}