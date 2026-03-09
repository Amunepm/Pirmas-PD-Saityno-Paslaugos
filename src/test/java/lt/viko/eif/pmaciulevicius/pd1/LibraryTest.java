package lt.viko.eif.pmaciulevicius.pd1;

import lt.viko.eif.pmaciulevicius.pd1.model.Library;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class LibraryTest {

    @Test
    void shouldCreateLibraryAndSetFieldsCorrectly() {

        Library library = new Library();

        library.setName("Central Library");
        library.setEstablishedYear(1995);
        library.setRating(4.5f);
        library.setOpen(true);
        library.setCategory('A');

        Assertions.assertEquals("Central Library", library.getName());
        Assertions.assertEquals(1995, library.getEstablishedYear());
        Assertions.assertEquals(4.5f, library.getRating());
        Assertions.assertTrue(library.isOpen());
        Assertions.assertEquals('A', library.getCategory());
    }
}
