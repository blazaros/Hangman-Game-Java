import java.util.ArrayList;
import java.util.Random;

public class Dictionary {
    
    // Λίστα δυναμικού μεγέθους που αποθηκεύει όλες τις διαθέσιμες λέξεις
    private ArrayList<String> words;
    // Αντικείμενο Random για την παραγωγή του τυχαίου index
    private Random random;

    public Dictionary() {
        words = new ArrayList<>(); // Δημιουργία της κενής λίστας
        loadWords();               // Γέμισμα της λίστας με τις λέξεις μας
        random = new Random();     // Αρχικοποίηση της γεννήτριας τυχαίων αριθμών
    }

    /*
     * Γεμίζει την ArrayList με τις προκαθορισμένες λέξεις του παιχνιδιού.
     * Είναι private γιατί καλείται αποκλειστικά μέσα από τον Constructor κατά τη δημιουργία του αντικειμένου.
     */
    private void loadWords() {
        words.add("UNIVERSITY");
        words.add("COMPUTER");
        words.add("LAPTOP");
        words.add("HEADPHONES");
        words.add("FUZZY");
        words.add("DOG");
        words.add("KEYHOLE");
        words.add("TELEPHONE");
        words.add("PRINTER");
        words.add("BUILDING");
        words.add("POTATO");
        words.add("ANIMAL");
        words.add("MINIMALISTIC");
        words.add("VEGETABLES");
        words.add("CLOTHES");
        words.add("HEART");
        words.add("SMOKER");
        words.add("LOVE");
        words.add("HEAVEN");
        words.add("ENJOYER");
        words.add("DIAMOND");
        words.add("EMERALD");
        words.add("MIND");
    }

    
    // Επιλέγει και επιστρέφει μια τυχαία λέξη από το λεξικό.
    
    public String getRandomWord() {
        // Παράγει έναν τυχαίο ακέραιο από το 0 έως το μέγεθος της λίστας (αποκλειστικά)
        int randomIndex = random.nextInt(words.size());
        
        // Επιστρέφει τη λέξη που βρίσκεται σε αυτό το τυχαίο index
        return words.get(randomIndex);
    }
}