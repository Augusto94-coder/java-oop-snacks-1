import org.java.oop.snack1.*;

public class Main {
    public static void main(String[] args) {
        
        Studente s1 = new Studente("Giacomo", "Uno", 24);
        Studente s2 = new Studente("Maria", "Due", 21);
        Studente s3 = new Studente("Giacomo", "Tre", 24);
        Studente s4 = new Studente("Maria", "Quattro", 21);
        Studente s5 = new Studente("Giacomo", "Cinque", 24);
        Studente s6 = new Studente("Maria", "Sei", 21);
        Studente s7 = new Studente("Giacomo", "Sette", 24);
        Studente s8 = new Studente("Maria", "Otto", 21);
        Studente s9 = new Studente("Giacomo", "Nove", 24);
        Studente s10 = new Studente("Maria", "Dieci", 21);
        Studente s11 = new Studente("Maria", "Undici", 21);


        RegistroStudenti registro = new RegistroStudenti();
        registro.aggiungiStudente(s1);
        registro.aggiungiStudente(s2);
        registro.aggiungiStudente(s3);
        registro.aggiungiStudente(s4);
        registro.aggiungiStudente(s5);
        registro.aggiungiStudente(s6);
        registro.aggiungiStudente(s7);
        registro.aggiungiStudente(s8);
        registro.aggiungiStudente(s9);
        registro.aggiungiStudente(s10);
        registro.aggiungiStudente(s11);
        
        registro.stampaStudenti();

        
        ContoBancario conto = new ContoBancario("IT00X123456789");
        System.out.println("Saldo corrente: " + conto.getSaldo());
        conto.deposita(100);
        System.out.println("Saldo corrente: " + conto.getSaldo());
        conto.preleva(30);
        System.out.println("Saldo corrente: " + conto.getSaldo());

        
    }
}