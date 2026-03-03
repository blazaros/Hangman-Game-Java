
// Εκκίνηση παιχνιδιού
public class Main {
    
    public static void main(String[] args) {
        
        // 1. Δημιουργία ενός νέου αντικειμένου του παιχνιδιού Κρεμάλας
        HangmanGame hangmanGame = new HangmanGame();
        
        // 2. Κλήση της μεθόδου που εμφανίζει το αρχικό μενού (GUI)
        hangmanGame.showMainMenu();
    }
}