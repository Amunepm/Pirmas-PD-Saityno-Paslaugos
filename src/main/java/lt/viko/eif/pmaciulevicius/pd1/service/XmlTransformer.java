package lt.viko.eif.pmaciulevicius.pd1.service;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;
import lt.viko.eif.pmaciulevicius.pd1.model.Library;
import org.xml.sax.SAXException;

import javax.xml.XMLConstants;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import java.io.File;

/**
Klase atsakinga uz objektu transformavima tarp POJO ir XML formato.

Si klase leidzia:
- paversti Java objekta i XML dokumenta;
- nuskaityti XML dokumenta ir paversti ji i Java objekta;
- validuoti XML dokumenta pagal pateikta XSD schema.
*/
public class XmlTransformer {

    /**
     * Pavercia Library objekta i XML dokumenta ir issaugo ji nurodytame faile.
     * @param library objektas, kuris bus transformuojamas i XML
     * @param outputFilePath kelias iki failo, kuriame bus issaugotas XML dokumentas
     * @throws JAXBException jei transformacijos metu ivyksta klaida
     */
    public void transformToXML(Library library, String outputFilePath) throws JAXBException {
        JAXBContext context = JAXBContext.newInstance(Library.class);
        Marshaller marshaller = context.createMarshaller();
        marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
        marshaller.marshal(library, new File(outputFilePath));
    }

    /**
     * Nuskaito XML dokumenta, validuoja ji pagal XSD schema ir pavercia ji i Library objekta.
     *
     * @param xmlFilePath kelias iki XML dokumento
     * @param xsdFilePath kelias iki XSD schemos failo
     * @return Library objektas, sukurtas is XML dokumento
     * @throws JAXBException jei nepavyksta atlikti JAXB transformacijos
     * @throws SAXException jei XML dokumentas neatitinka XSD schemos
     */
    public Library transformToPOJO(String xmlFilePath, String xsdFilePath) throws JAXBException, SAXException {
        JAXBContext context = JAXBContext.newInstance(Library.class);
        Unmarshaller unmarshaller = context.createUnmarshaller();

        SchemaFactory schemaFactory = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
        Schema schema = schemaFactory.newSchema(new File(xsdFilePath));

        unmarshaller.setSchema(schema);

        return (Library) unmarshaller.unmarshal(new File(xmlFilePath));
    }
}
