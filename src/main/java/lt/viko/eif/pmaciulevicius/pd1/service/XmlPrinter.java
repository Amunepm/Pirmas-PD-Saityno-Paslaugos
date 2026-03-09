package lt.viko.eif.pmaciulevicius.pd1.service;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import lt.viko.eif.pmaciulevicius.pd1.model.Library;

/**
 * Klasė skirta Library objekto pavertimui į XML
 * ir jo atvaizdavimui konsolėje.
 *
 * Naudojama JAXB technologija objektui
 * konvertuoti į XML formatą.
 */
public class XmlPrinter {

    /**
     * Paverčia Library objektą į XML formatą
     * ir išspausdina jį konsolėje.
     *
     * @param library bibliotekos objektas, kuris bus paverstas į XML
     * @throws JAXBException jei transformacijos metu įvyksta klaida
     */
    public void printXmlToConsole(Library library) throws JAXBException {

        JAXBContext context = JAXBContext.newInstance(Library.class);
        Marshaller marshaller = context.createMarshaller();

        marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);

        marshaller.marshal(library, System.out);
    }
}