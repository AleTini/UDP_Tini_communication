package client;

import java.io.IOException;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;


public class MainClient {
    public static void main(String[] args) {
        String mess = "";

        Scanner sc = new Scanner(System.in);

        System.out.println("Scrivi messaggio: ");

        mess = sc.nextLine();

        int port = 3000;
        System.out.println("CLIENT");
        try {
            InetAddress serverAddress = InetAddress.getLocalHost(); //oggetto InetAddress
            DatagramSocket dSocket = new DatagramSocket(); //recupero datagramsocket
            System.out.println("Creazione della socket");


            DatagramPacket dpo = new DatagramPacket(mess.getBytes(), mess.length(), serverAddress, port);

            dSocket.send(dpo);

            System.out.println("Messaggio inviato");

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

        } catch (UnknownHostException | SocketException e) {
            System.err.println("Server non trovato o errore nella creazione/accesso della socket");
        }
        catch (IOException e) {
            System.err.println("Errore nell'invio o nella ricezione");
        }
    }
}