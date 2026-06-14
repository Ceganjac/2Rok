/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

import domen.Korisnik;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Aleksandar Čeganjac
 */
public class TblModelKorisnici extends AbstractTableModel {

    private List<Korisnik> korisnici;
    private String[] imenaKolona = {"ID", "Korisničko ime", "Korisnička šifra"};

    public TblModelKorisnici(List<Korisnik> korisnici) {
        this.korisnici = korisnici;
    }

    @Override
    public int getRowCount() {
        return korisnici.size();
    }

    @Override
    public int getColumnCount() {
        return 3;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {

        Korisnik k = korisnici.get(rowIndex);
        switch (columnIndex) {

            case 0:
                return k.getId();
            case 1:
                return k.getKorisnickomIme();
            case 2:
                return k.getKorisnickaSifra();
            default:
                return "nema vrednosti";
        }
    }

    @Override
    public String getColumnName(int column) {
        return imenaKolona[column];
    }

}
