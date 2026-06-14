/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package db;

import domen.Admin;
import domen.Korisnik;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Aleksandar Čeganjac
 */
public class DbBroker {

    private Connection konekcija;
    private static DbBroker instanca;
    private List<Korisnik> prijavljeni = new ArrayList();

    public static DbBroker vratiInstancu() {
        if (instanca == null) {
            instanca = new DbBroker();
        }
        return instanca;
    }

    public void connect() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/2rok";
        String ime = "root";
        String lozinka = "root";

        konekcija = DriverManager.getConnection(url, ime, lozinka);
    }

    public void disconnect() throws SQLException {
        konekcija.close();
    }

    public Admin prijavaAdmin(Admin admin) throws SQLException {
        connect();
        String upit = "SELECT * FROM admin WHERE mejl=? AND lozinka=?";

        PreparedStatement ps = konekcija.prepareStatement(upit);
        ps.setString(1, admin.getMejl());
        ps.setString(2, admin.getLozinka());

        ResultSet rs = ps.executeQuery();

        Admin rez = null;
        if (rs.next()) {
            rez = new Admin();
            rez.setId(rs.getInt("id"));
            rez.setMejl(rs.getString("mejl"));
            rez.setMejl(rs.getString("lozinka"));
            rez.setIme(rs.getString("ime"));
            rez.setPrezime(rs.getString("prezime"));

        }
        disconnect();
        return rez;
    }

    public Korisnik prijavaKorisnik(Korisnik k) throws SQLException {

        connect();
        String upit = "SELECT * FROM korisnik WHERE korisnicko_ime=? AND korisnicka_sifra=?";
        PreparedStatement ps = konekcija.prepareStatement(upit);
        ps.setString(1, k.getKorisnickomIme());
        ps.setString(2, k.getKorisnickaSifra());

        ResultSet rs = ps.executeQuery();
        Korisnik rez = null;

        if (rs.next()) {
            rez = new Korisnik();
            rez.setId(rs.getInt("id"));
            rez.setKorisnickomIme(rs.getString("korisnicko_ime"));
            rez.setKorisnickaSifra(rs.getString("korisnicka_sifra"));
            prijavljeni.add(rez);
        }

        disconnect();
        return rez;

    }
    
    public void odjavaKorisnika(Korisnik k){
        for(int i = 0; i< prijavljeni.size();i++){
            if (prijavljeni.get(i).getId() == prijavljeni.get(i).getId()){
                prijavljeni.remove(i);
                return;
            }
        }
    }
    
    public List<Korisnik> vratiPrijavljene(){
        return prijavljeni;
    }

    public Korisnik dodajKorisnika(Korisnik k) throws SQLException {

        connect();
        String upit = "INSERT INTO korisnik(korisnicko_ime, korisnicka_sifra)VALUES (?,?)";
        PreparedStatement ps = konekcija.prepareStatement(upit, Statement.RETURN_GENERATED_KEYS);
        ps.setString(1, k.getKorisnickomIme());
        ps.setString(2, k.getKorisnickaSifra());

        ps.executeUpdate();

        ResultSet rs = ps.getGeneratedKeys();
        Korisnik rez = new Korisnik();
        if (rs.next()) {
            rez.setId(rs.getInt(1));
        }

        return rez;

    }

    public List<Korisnik> vratiSveKorisnike() throws SQLException {

        connect();
        String upit = "SELECT * FROM korisnik";
        PreparedStatement ps = konekcija.prepareStatement(upit);
        ResultSet rs = ps.executeQuery();

        List<Korisnik> korisnici = new ArrayList();
        while (rs.next()) {
            Korisnik k = new Korisnik();
            k.setId(rs.getInt("id"));
            k.setKorisnickomIme(rs.getString("korisnicko_ime"));
            k.setKorisnickaSifra(rs.getString("korisnicka_sifra"));
            korisnici.add(k);
        }

        return korisnici;

    }

}
