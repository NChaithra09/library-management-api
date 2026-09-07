package com.library.library_management_api.controller;

import com.library.library_management_api.entity.Book;
import com.library.library_management_api.service.BookService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

class BookControllerTest {

    @InjectMocks
    private BookController bookController;

    @Mock
    private BookService bookService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void getBooks_returnsListOfBooks() {
        Book book1 = new Book("Book One", "Author One", "Description One", "ISBN001", true);
        Book book2 = new Book("Book Two", "Author Two", "Description Two", "ISBN002", true);
        when(bookService.getAllBooks()).thenReturn(Arrays.asList(book1, book2));

        List<Book> books = bookController.getBooks();

        assertEquals(2, books.size());
        assertEquals("Book One", books.get(0).getTitle());
        assertEquals("Book Two", books.get(1).getTitle());
    }

    @Test
    void getBook_returnsSpecificBookById() {
        Book book = new Book("Book One", "Author One", "Description One", "ISBN001", true);
        when(bookService.getBookById(1L)).thenReturn(book);

        Book foundBook = bookController.getBook(1L);

        assertEquals("Book One", foundBook.getTitle());
    }

    @Test
    void createBook_successfullyCreatesNewBook() {
        Book book = new Book("New Book", "New Author", "New Description", "ISBN003", true);
        Book createdBook = new Book("New Book", "New Author", "New Description", "ISBN003", true);
        when(bookService.createBook(any(Book.class))).thenReturn(createdBook);

        Book result = bookController.createBook(book);

        assertEquals("New Book", result.getTitle());
        verify(bookService, times(1)).createBook(any(Book.class));
    }

    @Test
    void updateBook_successfullyUpdatesExistingBook() {
        Book book = new Book("Updated Book", "Updated Author", "Updated Description", "ISBN004", true);
        Book updatedBook = new Book("Updated Book", "Updated Author", "Updated Description", "ISBN004", true);
        when(bookService.updateBook(eq(1L), any(Book.class))).thenReturn(updatedBook);

        Book result = bookController.updateBook(1L, book);

        assertEquals("Updated Book", result.getTitle());
        verify(bookService, times(1)).updateBook(eq(1L), any(Book.class));
    }

    @Test
    void deleteBook_successfullyDeletesBookById() {
        doNothing().when(bookService).deleteBook(1L);

        String response = bookController.deleteBook(1L);

        assertEquals("Book deleted successfully", response);
        verify(bookService, times(1)).deleteBook(1L);
    }
}