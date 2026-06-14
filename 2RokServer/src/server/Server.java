/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

/**
 *
 * @author Aleksandar Čeganjac
 */
public class Server {

    private boolean signal = false;
    private ServerSocket ss;
    private static Server server;
    
    public static Server vratiIstancu(){
        if (server == null) server = new Server();
        return server;
    }

    public void pokreni() throws IOException {

        signal = true;
        ss = new ServerSocket(9000);
        System.out.println("Server je pokrenut ...");

        while (signal) {

            Socket ks = ss.accept();
            System.out.println("Klijent povezan ...");
            KlijentskaNit3 nit = new KlijentskaNit3(ks);
            nit.start();
        }

    }

    public void zaustavi() throws IOException {
        signal = false;
        ss.close();
    }

}
