package com.library.library_management_api.controller;

import com.library.library_management_api.entity.Book;
import com.library.library_management_api.service.BookService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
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
    void testGetBooks() {
        Book book1 = new Book("Book One", "Author One", "Description One", "ISBN001", true);
        Book book2 = new Book("Book Two", "Author Two", "Description Two", "ISBN002", true);
        List<Book> books = Arrays.asList(book1, book2);

        when(bookService.getAllBooks()).thenReturn(books);

        List<Book> result = bookController.getBooks();

        assertEquals(2, result.size());
        verify(bookService, times(1)).getAllBooks();
    }

    @Test
    void testGetBookById() {
        Book book = new Book("Book One", "Author One", "Description One", "ISBN001", true);

        when(bookService.getBookById(1L)).thenReturn(book);

        Book result = bookController.getBook(1L);

        assertEquals("Book One", result.getTitle());
        verify(bookService, times(1)).getBookById(1L);
    }

    @Test
    void testCreateBook() {
        Book book = new Book("New Book", "New Author", "New Description", "ISBN003", true);
        Book createdBook = new Book("New Book", "New Author", "New Description", "ISBN003", true);
        createdBook.setId(1L); // Set an ID for the created book

        when(bookService.createBook(any(Book.class))).thenReturn(createdBook);

        Book result = bookController.createBook(book);

        assertNotNull(result.getId());
        assertEquals("New Book", result.getTitle());
        verify(bookService, times(1)).createBook(any(Book.class));
    }

    @Test
    void testUpdateBook() {
        Book book = new Book("Updated Book", "Updated Author", "Updated Description", "ISBN004", true);
        Book updatedBook = new Book("Updated Book", "Updated Author", "Updated Description", "ISBN004", true);
        updatedBook.setId(1L); // Set an ID for the updated book

        when(bookService.updateBook(eq(1L), any(Book.class))).thenReturn(updatedBook);

        Book result = bookController.updateBook(1L, book);

        assertEquals("Updated Book", result.getTitle());
        verify(bookService, times(1)).updateBook(eq(1L), any(Book.class));
    }

    @Test
    void testDeleteBook() {
        doNothing().when(bookService).deleteBook(1L);

        String result = bookController.deleteBook(1L);

        assertEquals("Book deleted successfully", result);
        verify(bookService, times(1)).deleteBook(1L);
    }
}