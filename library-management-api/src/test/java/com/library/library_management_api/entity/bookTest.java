package com.library.library_management_api.entity;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BookTest {

    private Book book;

    @BeforeEach
    public void setUp() {
        book = new Book("Effective Java", "Joshua Bloch", "Programming", "978-0134686097", true);
    }

    @Test
    public void testCreationOfBookWithAllAttributes() {
        assertNotNull(book);
        assertEquals("Effective Java", book.getTitle());
        assertEquals("Joshua Bloch", book.getAuthor());
        assertEquals("Programming", book.getGenre());
        assertEquals("978-0134686097", book.getIsbn());
        assertTrue(book.isAvailable());
    }

    @Test
    public void testGettersAndSetters() {
        book.setTitle("Clean Code");
        book.setAuthor("Robert C. Martin");
        book.setGenre("Programming");
        book.setIsbn("978-0136083238");
        book.setAvailable(false);

        assertEquals("Clean Code", book.getTitle());
        assertEquals("Robert C. Martin", book.getAuthor());
        assertEquals("Programming", book.getGenre());
        assertEquals("978-0136083238", book.getIsbn());
        assertFalse(book.isAvailable());
    }

    @Test
    public void testDefaultConstructorInitializesAttributesCorrectly() {
        Book defaultBook = new Book();
        assertNull(defaultBook.getTitle());
        assertNull(defaultBook.getAuthor());
        assertNull(defaultBook.getGenre());
        assertNull(defaultBook.getIsbn());
        assertFalse(defaultBook.isAvailable());
    }
}