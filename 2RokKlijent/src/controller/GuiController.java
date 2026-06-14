/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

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
public class GuiController {

    private static GuiController instanca;
    private Socket socket;
    private ObjectOutputStream izlazni;
    private ObjectInputStream ulazni;

    public static GuiController vratiInstancu() {

        if (instanca == null) {
            instanca = new GuiController();
        }
        return instanca;
    }
    
    public GuiController(){
        try {
            socket = new Socket("localhost",9000);
            izlazni = new ObjectOutputStream(socket.getOutputStream());
            ulazni = new ObjectInputStream(socket.getInputStream());
        } catch (IOException ex) {
            System.getLogger(GuiController.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
    
    public Korisnik prijavaKorisnika(Korisnik korisnik) throws Exception{
        
        // pravljenje zahteva
        Zahtev zahtev = new Zahtev();
        zahtev.setKorisnik(korisnik);
        zahtev.setOperacija(Operacija.PRIJAVA);
        
        // slanje zahteva
        izlazni.writeObject(zahtev);
        izlazni.flush();
        
        // primanje odgovora
        Odgovor odg = (Odgovor) ulazni.readObject();
        if(odg.getEx() == null){
            return odg.getKorisnik();
        }
        else{
            throw odg.getEx();
        }
    }
    
    public Korisnik odjavaKorisnika(Korisnik korisnik) throws Exception{
    
        // pravljenje zahteva
        Zahtev z = new Zahtev();
        z.setKorisnik(korisnik);
        z.setOperacija(Operacija.ODJAVA);
        
        // slanje zahteva
        izlazni.writeObject(z);
        izlazni.flush();
        
        // primanje odgovora
        Odgovor odg = (Odgovor) ulazni.readObject();
        if(odg.getEx() == null){
            return odg.getKorisnik();
        }
        else{
            throw odg.getEx();
        }
        
    }
    
    

}
