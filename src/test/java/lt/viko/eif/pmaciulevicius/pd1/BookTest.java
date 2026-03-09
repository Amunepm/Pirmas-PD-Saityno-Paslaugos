package lt.viko.eif.pmaciulevicius.pd1;

import lt.viko.eif.pmaciulevicius.pd1.model.Book;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class BookTest {

    @Test
    void shouldCreateBookAndSetFieldsCorrectly() {

        Book book = new Book();

        book.setTitle("Java Basics");
        book.setAuthor("John Doe");
        book.setPages(250);

        Assertions.assertEquals("Java Basics", book.getTitle());
        Assertions.assertEquals("John Doe", book.getAuthor());
        Assertions.assertEquals(250, book.getPages());
    }
}
