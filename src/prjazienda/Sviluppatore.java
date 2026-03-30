/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prjazienda;

import java.time.LocalDate;

/**
 *
 * @author coppolag
 */
public class Sviluppatore extends Dipendente {

    public Sviluppatore(int id, String nome, String cognome, String dipartimento, double stipendio, LocalDate dataAssunzione) {
        super(id, nome, cognome, dipartimento, stipendio, dataAssunzione);
    }

    @Override
    public double calcolaStipendio() {
        return stipendio + 1000; // bonus fisso
    }
}
