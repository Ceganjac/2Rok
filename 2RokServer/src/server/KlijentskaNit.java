/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import db.DbBroker;
import domen.Korisnik;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import komunikacija.Odgovor;
import komunikacija.Operacija;
import komunikacija.Zahtev;

/**
 *
 * @author Aleksandar Čeganjac
 */
public class KlijentskaNit extends Thread {

    private final Socket socket;
    private final ObjectInputStream ulazni;
    private final ObjectOutputStream izlazni;

    public KlijentskaNit(Socket socket) throws IOException {
        this.socket = socket;
        ulazni = new ObjectInputStream(socket.getInputStream());
        izlazni = new ObjectOutputStream(socket.getOutputStream());
    }

    public void run() {

        while (true) {
            Odgovor odg = new Odgovor();
            try {
                // čitanje zahteva
                Zahtev z = (Zahtev) ulazni.readObject();
                // rastavljanje zahteva
                Operacija o = z.getOperacija();
                Korisnik k = z.getKorisnik();
                Korisnik korisnikRez;
                switch (o) {
                    case PRIJAVA:
                        korisnikRez = DbBroker.vratiInstancu().prijavaKorisnik(k);
                        odg.setKorisnik(korisnikRez);
                        break;
                    case ODJAVA:
                        DbBroker.vratiInstancu().odjavaKorisnika(k);
                }

            } catch (Exception ex) {
                ex.printStackTrace();
                odg.setEx(ex);
            }
            try {
                izlazni.writeObject(odg);
                izlazni.flush();
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }
}
