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
public class MainServer {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
       PrijavaServer ps = new PrijavaServer(null,true);
       ps.setLocationRelativeTo(null);
       ps.setVisible(true);
    }

}
