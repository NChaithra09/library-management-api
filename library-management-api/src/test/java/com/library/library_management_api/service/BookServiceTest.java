package com.library.library_management_api.service;

import com.library.library_management_api.entity.Book;
import com.library.library_management_api.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookService bookService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllBooks() {
        Book book1 = new Book();
        Book book2 = new Book();
        when(bookRepository.findAll()).thenReturn(Arrays.asList(book1, book2));

        assertEquals(2, bookService.getAllBooks().size());
        verify(bookRepository, times(1)).findAll();
    }

    @Test
    void testGetBookByIdExists() {
        Book book = new Book();
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));

        assertNotNull(bookService.getBookById(1L));
        verify(bookRepository, times(1)).findById(1L);
    }

    @Test
    void testGetBookByIdNotExists() {
        when(bookRepository.findById(1L)).thenReturn(Optional.empty());

        assertNull(bookService.getBookById(1L));
        verify(bookRepository, times(1)).findById(1L);
    }

    @Test
    void testCreateBook() {
        Book book = new Book();
        when(bookRepository.save(any(Book.class))).thenReturn(book);

        Book createdBook = bookService.createBook(book);
        assertNotNull(createdBook);
        assertTrue(createdBook.isAvailable());
        verify(bookRepository, times(1)).save(any(Book.class));
    }

    @Test
    void testUpdateBookExists() {
        Book existingBook = new Book();
        existingBook.setTitle("Old Title");
        when(bookRepository.findById(1L)).thenReturn(Optional.of(existingBook));

        Book updatedBook = new Book();
        updatedBook.setTitle("New Title");
        bookService.updateBook(1L, updatedBook);

        assertEquals("New Title", existingBook.getTitle());
        verify(bookRepository, times(1)).save(existingBook);
    }

    @Test
    void testUpdateBookNotExists() {
        when(bookRepository.findById(1L)).thenReturn(Optional.empty());

        assertNull(bookService.updateBook(1L, new Book()));
        verify(bookRepository, times(1)).findById(1L);
    }
}