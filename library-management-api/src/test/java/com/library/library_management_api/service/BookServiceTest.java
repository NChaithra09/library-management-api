package com.library.library_management_api.service;

import com.library.library_management_api.entity.Book;
import com.library.library_management_api.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.util.Arrays;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class BookServiceTest {

    private BookRepository bookRepository;
    private BookService bookService;

    @BeforeEach
    void setUp() {
        bookRepository = mock(BookRepository.class);
        bookService = new BookService(bookRepository);
    }

    @Test
    void testGetAllBooksReturnsListOfBooks() {
        Book book1 = new Book();
        Book book2 = new Book();
        when(bookRepository.findAll()).thenReturn(Arrays.asList(book1, book2));

        var books = bookService.getAllBooks();

        assertEquals(2, books.size());
        verify(bookRepository).findAll();
    }

    @Test
    void testGetBookByIdReturnsCorrectBook() {
        Book book = new Book();
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));

        var foundBook = bookService.getBookById(1L);

        assertNotNull(foundBook);
        assertEquals(book, foundBook);
        verify(bookRepository).findById(1L);
    }

    @Test
    void testCreateBookSetsItAsAvailableAndSavesIt() {
        Book book = new Book();
        when(bookRepository.save(any(Book.class))).thenReturn(book);

        var createdBook = bookService.createBook(book);

        assertTrue(createdBook.isAvailable());
        verify(bookRepository).save(any(Book.class));
    }

    @Test
    void testUpdateBookModifiesItsPropertiesCorrectly() {
        Book existingBook = new Book();
        existingBook.setTitle("Old Title");
        when(bookRepository.findById(1L)).thenReturn(Optional.of(existingBook));
        when(bookRepository.save(any(Book.class))).thenReturn(existingBook);

        Book updatedBook = new Book();
        updatedBook.setTitle("New Title");

        var result = bookService.updateBook(1L, updatedBook);

        assertNotNull(result);
        assertEquals("New Title", existingBook.getTitle());
        verify(bookRepository).findById(1L);
        verify(bookRepository).save(existingBook);
    }

    @Test
    void testDeleteBookRemovesItFromRepository() {
        doNothing().when(bookRepository).deleteById(1L);

        bookService.deleteBook(1L);

        verify(bookRepository).deleteById(1L);
    }
}