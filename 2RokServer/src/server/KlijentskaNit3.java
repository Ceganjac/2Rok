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
public class KlijentskaNit3 extends Thread {

    private final Socket socket;
    private final ObjectOutputStream izlazni;
    private final ObjectInputStream ulazni;

    public KlijentskaNit3(Socket socket) throws IOException {

        this.socket = socket;
        izlazni = new ObjectOutputStream(socket.getOutputStream());
        ulazni = new ObjectInputStream(socket.getInputStream());

    }
    
    @Override
    public void run(){
        
        Odgovor odg = new Odgovor();
    
        try {
            // primanje zahteva
            Zahtev z = (Zahtev) ulazni.readObject();
            // rastavljanje zahteva
            Korisnik k = z.getKorisnik();
            Operacija op = z.getOperacija();
            
            switch(op){
                case Operacija.PRIJAVA:
                    Korisnik rez;
                    rez = DbBroker.vratiInstancu().prijavaKorisnik(k);
                    odg.setKorisnik(rez);
                    break;
            }
            
        } catch (Exception ex) {
            ex.printStackTrace();
            odg.setEx(ex);
        } 
        
        try {
            // slanje odgovora
            izlazni.writeObject(odg);
            izlazni.flush();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
        
        
    }

}
