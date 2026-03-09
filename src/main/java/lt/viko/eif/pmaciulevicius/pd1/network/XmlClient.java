package lt.viko.eif.pmaciulevicius.pd1.network;

import java.io.IOException;
import java.io.InputStream;
import java.net.Socket;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Klientinė programa, skirta gauti XML dokumentą iš serverio per tinklą.
 *
 * Ši klasė prisijungia prie serverio naudodama socket ryšį,
 * priima XML failą ir išsaugo jį lokaliame kataloge.
 */
public class XmlClient {

    /**
     * Programos paleidimo metodas.
     *
     * @param args programos argumentai
     */
    public static void main(String[] args) {
        new XmlClient().receiveXml("localhost", 5000);
    }

    /**
     * Prisijungia prie serverio ir gauna XML dokumentą.
     *
     * Gautas XML failas išsaugomas projekte kaip
     * ReceivedLibrary.xml failas.
     *
     * @param host serverio adresas
     * @param port serverio prievadas
     */
    public void receiveXml(String host, int port) {

        Path outputPath = Path.of("src/main/resources/ReceivedLibrary.xml");

        try (Socket socket = new Socket(host, port);
             InputStream inputStream = socket.getInputStream()) {

            System.out.println("Prisijungta prie serverio!");

            byte[] data = inputStream.readAllBytes();
            Files.write(outputPath, data);

            System.out.println("XML failas gautas ir issaugotas!");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}