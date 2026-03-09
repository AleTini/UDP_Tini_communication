package client;

import javax.xml.crypto.Data;
import java.io.IOException;
import java.net.*;


public class MainClient {
    public static void main(String[] args) {
        String mess = "Ciao";
        int port = 3000;
        System.out.println("CLIENT");
        try {
            InetAddress serverAddress = InetAddress.getLocalHost(); //oggetto InetAddress
            DatagramSocket dSocket = new DatagramSocket();
            System.out.println("Creazione della socket");

            DatagramPacket dpo = new DatagramPacket(mess.getBytes(), mess.length(), serverAddress, port);

            dSocket.send(dpo);

            System.out.println("Messaggio inviato");

            byte[] bufferIn = new byte[256];

            //Ricezione
            DatagramPacket dpi = new DatagramPacket(bufferIn, bufferIn.length);
            dSocket.receive(dpi);
            System.out.println("Ricezione effettuata: " + dpi);

        } catch (UnknownHostException | SocketException e) {
            throw new RuntimeException(e);
        }
        catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}