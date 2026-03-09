package lt.viko.eif.pmaciulevicius.pd1;

import lt.viko.eif.pmaciulevicius.pd1.model.Book;
import lt.viko.eif.pmaciulevicius.pd1.model.Library;
import lt.viko.eif.pmaciulevicius.pd1.service.XmlTransformer;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

public class XmlTransformerTest {

    @Test
    void shouldTransformPojoToXmlAndBackToPojo() throws Exception {
        XmlTransformer transformer = new XmlTransformer();

        Library library = new Library();
        library.setName("Test Library");
        library.setEstablishedYear(2000);
        library.setRating(4.2f);
        library.setOpen(true);
        library.setCategory('A');

        List<Book> books = new ArrayList<>();

        Book b1 = new Book();
        b1.setTitle("Java Programming");
        b1.setAuthor("Author One");
        b1.setPages(300);

        books.add(b1);
        library.setBooks(books);

        String xmlPath = "src/test/resources/testLibrary.xml";
        String xsdPath = "src/main/resources/Library.xsd";

        transformer.transformToXML(library, xmlPath);
        Library loadedLibrary = transformer.transformToPOJO(xmlPath, xsdPath);

        Assertions.assertNotNull(loadedLibrary);
        Assertions.assertEquals("Test Library", loadedLibrary.getName());
        Assertions.assertEquals(2000, loadedLibrary.getEstablishedYear());
        Assertions.assertEquals(4.2f, loadedLibrary.getRating());
        Assertions.assertTrue(loadedLibrary.isOpen());
        Assertions.assertEquals('A', loadedLibrary.getCategory());

        Assertions.assertNotNull(loadedLibrary.getBooks());
        Assertions.assertEquals(1, loadedLibrary.getBooks().size());
        Assertions.assertEquals("Java Programming", loadedLibrary.getBooks().get(0).getTitle());
        Assertions.assertEquals("Author One", loadedLibrary.getBooks().get(0).getAuthor());
        Assertions.assertEquals(300, loadedLibrary.getBooks().get(0).getPages());
    }
}