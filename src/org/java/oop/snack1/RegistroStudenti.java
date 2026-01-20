package org.java.oop.snack1;


public class RegistroStudenti {
    private Studente[] studenti;
    private int numeroStudenti;

    public RegistroStudenti() {
        this.studenti = new Studente[10]; 
        this.numeroStudenti = 0;
    }

    public void aggiungiStudente(Studente s) {
        if (s == null) return;
  
        if (numeroStudenti == studenti.length) {
            System.out.println("Array pieno! Creo un nuovo array di dimensione " + (studenti.length * 2));
            Studente[] nuovo = new Studente[studenti.length * 2];
            for (int i = 0; i < studenti.length; i++) {
                nuovo[i] = studenti[i];
            }
            studenti = nuovo;
        }

        studenti[numeroStudenti] = s;
        numeroStudenti++;
    }

    public void stampaStudenti() {
        System.out.println("=== Registro Studenti ===");

        if (numeroStudenti == 0) {
            System.out.println("Nessuno studente presente.");
            return;
        }

        for (int i = 0; i < numeroStudenti; i++) {
            System.out.println((i + 1) + ") " + studenti[i].getInfo());
        }
    }
}