package server;

import java.io.IOException;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

public class MainServer {
    public static void main(String[] args) {
        System.out.println("SERVER");
        try {
            DatagramSocket dSocket = new DatagramSocket(3000); //primitiva socket() e bind()
            //potrebbe richiamare una BindException
            byte[] bufferIn = new byte[256];

            //Ricezione
            DatagramPacket dpi = new DatagramPacket(bufferIn, bufferIn.length);
            dSocket.receive(dpi); //metodo bloccante
            String risposta = new String(
                    dpi.getData(),
                    0,
                    dpi.getLength(),
                    StandardCharsets.UTF_8
            );
            System.out.println("Ricezione effettuata: " + risposta + ", porta: " + dpi.getPort());

            //Invio messaggio
            String mess = new String(dpi.getData(), 0, dpi.getLength());
            InetAddress clientAddress = dpi.getAddress(); //prendo l'indirizzo verso dove inviare
            int port = dpi.getPort();//prendo la porta verso dove inviare

            //invio il messaggio verso il client
            DatagramPacket dpo = new DatagramPacket(mess.getBytes(), mess.length(), clientAddress, port);
            dSocket.send(dpo);


        } catch (SocketException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);

        }

    }
}
