package lt.viko.eif.pmaciulevicius.pd1.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Klasė skirta XML failo nuskaitymui iš disko.
 *
 * Ši klasė nuskaito XML dokumentą iš nurodyto failo
 * ir grąžina jo turinį baitų masyvo pavidalu,
 * kuris vėliau gali būti siunčiamas per tinklą.
 */
public class XmlFileReader {

    /**
     * Nuskaito XML failą ir grąžina jo turinį baitų masyvu.
     *
     * @param filePath kelias iki XML failo
     * @return XML failo turinys baitų masyvu
     * @throws IOException jei nepavyksta nuskaityti failo
     */
    public byte[] readXmlBytes(String filePath) throws IOException {
        return Files.readAllBytes(Path.of(filePath));
    }
}