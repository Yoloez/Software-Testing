//package org.example;

import org.example.BookModel;
import org.example.LibraryController;
import org.example.NotificationService;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InOrder;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LibraryControllerTest {

    @Mock
    private BookModel bookModel;
    @Mock
    private NotificationService notificationService;
    @InjectMocks
    private LibraryController libraryController;

    @Test
    @DisplayName("Test 1: Cek Ketersediaan Buku")
    void testCheckAvailability() {
        when(bookModel.isAvailable("B01")).thenReturn(true);
        when(bookModel.isAvailable("B02")).thenReturn(false);
        assertTrue(libraryController.checkAvailability("B01"));
        assertFalse(libraryController.checkAvailability("B02"));
    }

    @Test
    @DisplayName("Test 2a: Peminjaman dipanggil jika buku tersedia")
    void testBorrowBookWhenAvailable() {
        String bookId = "B01";

        when(bookModel.isAvailable(bookId)).thenReturn(true);
        libraryController.borrowBookById(bookId);
        verify(bookModel, times(1)).borrowBook(bookId);
    }

    @Test
    @DisplayName("Test 2b: Peminjaman TIDAK dipanggil jika buku tidak tersedia")
    void testBorrowBookWhenNotAvailable() {
        String bookId = "B02";
        when(bookModel.isAvailable(bookId)).thenReturn(false);
        libraryController.borrowBookById(bookId);
        verify(bookModel, never()).borrowBook(anyString());
    }

    @Test
    @DisplayName("Test 3: Verifikasi urutan proses getAllBooks -> Borrow -> Notify")
    void testBorrowBookWithNotificationOrder() {
        String title = "Belajar Mockito";
        String username = "Hanan";

        libraryController.borrowBookWithNotification(title, username);

        InOrder inOrder = inOrder(bookModel, notificationService);

        inOrder.verify(bookModel).getAllBooks();


        inOrder.verify(bookModel).borrowBookByTitle(title, username);
        inOrder.verify(notificationService).sendNotification(username, title);
    }
}