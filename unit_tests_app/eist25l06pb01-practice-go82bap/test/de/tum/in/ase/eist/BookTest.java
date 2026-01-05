package de.tum.in.ase.eist;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class BookTest {

	// TODO 1: Test getTitle()
    @Test public void testGetTitle() {
        Book book = new Book("asd", "asd", new String[]{"", ""});
        assertEquals(book.getTitle(), "asd");
    }
	// TODO 2: Test getAuthor()
    @Test public void testGetAuthor() {
        Book book = new Book("asd", "asd", new String[]{"", ""});
        assertEquals(book.getAuthor(), "asd");
    }

    // TODO 3: Test getPageCount() when zero pages
    @Test public void testNoPages() {
        Book book = new Book("asd", "asd", new String[]{});
        assertEquals(book.getPageCount(), 0);
    }

    // TODO 4: Test getPageCount() when three pages
    @Test public void testThreePages() {
        Book book = new Book("asd", "asd", new String[]{"", "", ""});
        assertEquals(book.getPageCount(), 3);
    }

}
