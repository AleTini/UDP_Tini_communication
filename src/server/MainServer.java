package server;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;

public class MainServer {
    public static void main(String[] args){
        System.out.println("SERVER");
        try {
            DatagramSocket dSocket = new DatagramSocket(3000);
            byte[] bufferIn = new byte[256];

            //Ricezione
            DatagramPacket dpi = new DatagramPacket(bufferIn, bufferIn.length);
            dSocket.receive(dpi);
            System.out.println("Ricezione effettuata: " + dpi);

            //Invio messaggio
            String mess = new String(dpi.getData(), 0, dpi.getLength());
            InetAddress clientAddress = dpi.getAddress();
            int port = dpi.getPort();

            DatagramPacket dpo = new DatagramPacket(mess.getBytes(), mess.length(), clientAddress, port);
            dSocket.send(dpo);




        } catch (SocketException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
