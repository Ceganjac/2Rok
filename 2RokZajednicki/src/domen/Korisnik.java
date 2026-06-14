/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.io.Serializable;

/**
 *
 * @author Aleksandar Čeganjac
 */
public class Korisnik implements Serializable {

    private int id;
    private String korisnickomIme;
    private String korisnickaSifra;
    private boolean ulogovan;

    public Korisnik() {
    }

    public Korisnik(int id, String korisnickomIme, String korisnickaSifra, boolean ulogovan) {
        this.id = id;
        this.korisnickomIme = korisnickomIme;
        this.korisnickaSifra = korisnickaSifra;
        this.ulogovan = ulogovan;
    }

    public boolean isUlogovan() {
        return ulogovan;
    }

    public void setUlogovan(boolean ulogovan) {
        this.ulogovan = ulogovan;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getKorisnickomIme() {
        return korisnickomIme;
    }

    public void setKorisnickomIme(String korisnickomIme) {
        this.korisnickomIme = korisnickomIme;
    }

    public String getKorisnickaSifra() {
        return korisnickaSifra;
    }

    public void setKorisnickaSifra(String korisnickaSifra) {
        this.korisnickaSifra = korisnickaSifra;
    }

}
