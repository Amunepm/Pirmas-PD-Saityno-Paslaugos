package lt.viko.eif.pmaciulevicius.pd1.service;

import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;

/**
 * Klasė skirta XML failo siuntimui klientui per tinklą.
 *
 * Ši klasė paima XML duomenis baitų masyvo pavidalu
 * ir išsiunčia juos per socket ryšį prijungtam klientui.
 */
public class XmlFileSender {

    /**
     * Išsiunčia XML duomenis per socket ryšį.
     *
     * @param socket aktyvus ryšys su klientu
     * @param data XML failo turinys baitų masyvo pavidalu
     * @throws IOException jei siuntimo metu įvyksta klaida
     */
    public void send(Socket socket, byte[] data) throws IOException {
        OutputStream out = socket.getOutputStream();
        out.write(data);
        out.flush();
    }
}