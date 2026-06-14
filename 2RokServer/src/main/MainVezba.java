/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package main;

import ui.PrijavaServer;

/**
 *
 * @author Aleksandar Čeganjac
 */
public class MainVezba {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        String s = "Ovo je25 tekst";

        if(s.matches(".*\\d.*")){
            System.out.println("Sadrzi broj !");
        }
        else{
            System.out.println("Ne sadrzi broj !");
        }

    }

}
