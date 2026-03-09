package lt.viko.eif.pmaciulevicius.pd1;

import lt.viko.eif.pmaciulevicius.pd1.model.Book;
import lt.viko.eif.pmaciulevicius.pd1.model.Library;
import lt.viko.eif.pmaciulevicius.pd1.repository.LibraryRepository;
import lt.viko.eif.pmaciulevicius.pd1.service.XmlTransformer;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;

/**
 * Klasė skirta XML dokumento nuskaitymui, jo pavertimui į POJO objektą
 * ir gautų duomenų išsaugojimui duomenų bazėje.
 * <p>
 * Programa:
 * - nuskaito XML dokumentą;
 * - paverčia jį į Library objektą;
 * - susieja knygas su biblioteka;
 * - išsaugo duomenis H2 duomenų bazėje;
 * - atspausdina informaciją apie knygas konsolėje.
 */
public class XmlToPojoPrinter {

    /**
     * Programos paleidimo metodas.
     *
     * @param args programos argumentai
     */
    public static void main(String[] args) {
        try (ConfigurableApplicationContext context = new SpringApplicationBuilder(Application.class).web(WebApplicationType.NONE).run(args)) {

            LibraryRepository libraryRepository = context.getBean(LibraryRepository.class);

            XmlTransformer transformer = new XmlTransformer();

            Library library = transformer.transformToPOJO("src/main/resources/ReceivedLibrary.xml", "src/main/resources/Library.xsd");

            for (Book book : library.getBooks()) {
                book.setLibrary(library);
            }

            libraryRepository.save(library);

            System.out.println("Library issaugota i H2 duombaze.");

            System.out.println("Books:");
            for (Book book : library.getBooks()) {
                System.out.println("- " + book.getTitle());
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}