package lt.viko.eif.pmaciulevicius.pd1;

import lt.viko.eif.pmaciulevicius.pd1.model.Book;
import lt.viko.eif.pmaciulevicius.pd1.model.Library;
import lt.viko.eif.pmaciulevicius.pd1.service.XmlPrinter;

import java.util.ArrayList;
import java.util.List;

/**
 * Klasė skirta sukurti Library objektą ir paversti jį į XML formatą.
 *
 * Programa sukuria bibliotekos objektą su knygų sąrašu
 * ir panaudoja XmlPrinter klasę, kad atspausdintų
 * sugeneruotą XML dokumentą konsolėje.
 */
public class PojoToXmlPrinter {

    /**
     * Programos paleidimo metodas.
     *
     * Sukuriamas Library objektas su knygomis,
     * kuris vėliau paverčiamas į XML formatą
     * ir išspausdinamas konsolėje.
     *
     * @param args programos argumentai
     */
    public static void main(String[] args) {

        try {
            XmlPrinter printer = new XmlPrinter();

            Library library = new Library();
            library.setName("Console Library");
            library.setEstablishedYear(2020);
            library.setRating(4.7f);
            library.setOpen(true);
            library.setCategory('A');

            List<Book> books = new ArrayList<>();

            Book book1 = new Book();
            book1.setTitle("Java Fundamentals");
            book1.setAuthor("John Doe");
            book1.setPages(350);

            books.add(book1);

            library.setBooks(books);

            printer.printXmlToConsole(library);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}