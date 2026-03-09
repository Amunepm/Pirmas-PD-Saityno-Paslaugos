package lt.viko.eif.pmaciulevicius.pd1.network;

import lt.viko.eif.pmaciulevicius.pd1.service.XmlFileReader;
import lt.viko.eif.pmaciulevicius.pd1.service.XmlFileSender;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

/**
 * Serverio programa, skirta XML failo siuntimui klientui per tinklą.
 *
 * Serveris laukia kliento prisijungimo, nuskaito XML dokumentą
 * iš failo ir išsiunčia jį klientui naudojant socket ryšį.
 */
public class XmlServer {

    private final XmlFileReader reader = new XmlFileReader();
    private final XmlFileSender sender = new XmlFileSender();

    /**
     * Programos paleidimo metodas.
     *
     * @param args programos argumentai
     */
    public static void main(String[] args) {
        new XmlServer().start(5000);
    }

    /**
     * Paleidžia serverį ir laukia kliento prisijungimo.
     * Prisijungus klientui, XML failas yra nuskaitomas ir išsiunčiamas klientui.
     *
     * @param port serverio prievadas
     */
    public void start(int port) {

        String xmlPath = "src/main/resources/Library.xml";

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Serveris paleistas. Laukiame kliento...");

            try (Socket socket = serverSocket.accept()) {
                System.out.println("Klientas prijungtas!");

                byte[] xmlBytes = reader.readXmlBytes(xmlPath);
                sender.send(socket, xmlBytes);

                System.out.println("XML failas issiustas!");
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}