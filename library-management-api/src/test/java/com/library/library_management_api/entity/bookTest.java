package com.library.library_management_api.entity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BookTest {

    @Test
    void testCreationOfBookWithValidParameters() {
        Book book = new Book("Effective Java", "Joshua Bloch", "Programming", "978-0134686097", true);
        assertNotNull(book);
        assertEquals("Effective Java", book.getTitle());
        assertEquals("Joshua Bloch", book.getAuthor());
        assertEquals("Programming", book.getGenre());
        assertEquals("978-0134686097", book.getIsbn());
        assertTrue(book.isAvailable());
    }

    @Test
    void testSettingAndGettingTitleOfBook() {
        Book book = new Book();
        book.setTitle("Clean Code");
        assertEquals("Clean Code", book.getTitle());
    }

    @Test
    void testAvailabilityStatusOfBook() {
        Book book = new Book();
        book.setAvailable(true);
        assertTrue(book.isAvailable());

        book.setAvailable(false);
        assertFalse(book.isAvailable());
    }
}