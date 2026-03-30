/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package prjazienda;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

/**
 *
 * @author coppolag
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args){
        String ch = ",";
        String line;
        String labels = "";
        
        int cont=0;
        ArrayList<Dipendente> people = new ArrayList<>();
        try ( BufferedReader br = new BufferedReader(new FileReader("Dipendenti.csv"))) {

            labels=br.readLine();

            while ((line = br.readLine()) != null) {
                System.out.println("linea:" + line);
                String[] data = line.split(",");

                int id = Integer.parseInt(data[0]);
                String nome = data[1];
                String cognome = data[2];
                String ruolo = data[3];
                String dipartimento = data[4];
                double stipendio = Double.parseDouble(data[5]);
                LocalDate dataAssunzione = LocalDate.parse(data[6]);

                System.out.println("ruolo " + ruolo);

                if (ruolo.equals("Sviluppatore")) {
                    people.add(new Sviluppatore(id, nome, cognome, dipartimento, stipendio, dataAssunzione));
                }
                if (ruolo.equals("Contabile")) {
                    people.add(new Contabile(id, nome, cognome, dipartimento, stipendio, dataAssunzione));
                }
                if (ruolo.equals("Project Manager")) {
                    people.add(new ProjectManager(id, nome, cognome, dipartimento, stipendio, dataAssunzione));
                }
                cont++;
                
            }

        } catch (Exception e) {
            
            e.printStackTrace();
        }
        try(BufferedWriter writer = new BufferedWriter(new FileWriter("Nuovo.txt", true))){
                writer.write(labels);
    writer.newLine();

    // scrivo i dati
    for (Dipendente d : people) {
        String riga = d.getId() + "," +
                      d.getNome() + "," +
                      d.getCognome() + "," +
                      d.getClass().getName().replace(" ", "") + "," +
                      d.getDipartimento() + "," +
                      d.getStipendio() + "," +
                      d.getData();

        writer.write(riga);
        writer.newLine();
    }

} catch (IOException e) {
    e.printStackTrace();
}

    for (Dipendente d : people) {
        System.out.println(d.calcolaStipendio());
    }
for (Dipendente d : people) {
    departmentDetails(d);
}
    }
        static void departmentDetails(Dipendente d){
        if(d.getDipartimento().equals("IT")){
            System.out.println(d.getId() + "," +
                      d.getNome() + "," +
                      d.getCognome() + "," +
                      d.getClass().getName().replace(" ", "") + "," +
                      d.getDipartimento() + "," +
                      d.getStipendio() + "," +
                      d.getData());
        }

}
}


