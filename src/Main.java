import org.java.oop.snack1.*;

public class Main {
    public static void main(String[] args) {
        
        Studente s1 = new Studente("Giacomo", "Blu", 24);
        Studente s2 = new Studente("Maria", "Rossi", 21);

        RegistroStudenti registro = new RegistroStudenti();
        registro.aggiungiStudente(s1);
        registro.aggiungiStudente(s2);
        registro.stampaStudenti();

        
        ContoBancario conto = new ContoBancario("IT00X123456789");
        conto.deposita(100);
        System.out.println("Saldo corrente: " + conto.getSaldo());
        conto.preleva(30);
        System.out.println("Saldo corrente: " + conto.getSaldo());

        
    }
}