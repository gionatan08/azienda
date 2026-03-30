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
public abstract class Dipendente {
    private String nome, cognome, dipartimento;
    private int id;
    protected double stipendio;
    private LocalDate data;

    public Dipendente(int id, String nome, String cognome, String dipartimento,double stipendio, LocalDate dataAssunzione) {
        this.nome = nome;
        this.cognome = cognome;
        this.dipartimento = dipartimento;
        this.data = dataAssunzione;
        this.id = id;
        this.stipendio = stipendio;
    }

    public String getNome() {
        return nome;
    }

    public String getCognome() {
        return cognome;
    }

    public String getDipartimento() {
        return dipartimento;
    }

    public int getId() {
        return id;
    }

    public double getStipendio() {
        return stipendio;
    }

    public LocalDate getData() {
        return data;
    }
    
    public abstract double calcolaStipendio();
    
    @Override
    public String toString() {
        return "Dipendente{" + "nome=" + nome + ", cognome=" + cognome + ", dipartimento=" + dipartimento + ", id=" + id + ", stipendio=" + stipendio + ", data=" + data + '}';
    }


    
}
