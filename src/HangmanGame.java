import javax.swing.JOptionPane;

// Η βασική κλάση που διαχειρίζεται τη λογική της Κρεμάλας και το UI (JOptionPanes)
public class HangmanGame {
    private int maxGuesses = 8;
    private String guessedWord;
    private int remainingGuesses;
    private int wins;
    private int losses;
    private int totalGames;
    private String secretWord;
    private Dictionary dictionary;

    public HangmanGame() {
        totalGames = 0;
        wins = 0;
        losses = 0;
        dictionary = new Dictionary();
    }

    // Αρχική κατάσταση παιχνιδιού
    public void startNewGame() {
        totalGames++;
        remainingGuesses = maxGuesses;
        secretWord = dictionary.getRandomWord();
        guessedWord = "_".repeat(secretWord.length()); // Κρύβει τη λέξη με παύλες
        playGame();
    }

    // Το βασικό loop του παιχνιδιού
    public void playGame() {
        while (remainingGuesses > 0) {
            String message = "Ζωές που απομένουν: " + remainingGuesses + "\n\n"
                           + "Λέξη: " + guessedWord + "\n\n"
                           + "Μάντεψε ένα γράμμα:";

            String input = JOptionPane.showInputDialog(null, message, "Κρεμάλα", JOptionPane.QUESTION_MESSAGE);

            // Αν ο χρήστης πάτησε Cancel ή το 'Χ' στο παράθυρο
            if (input == null) {
                JOptionPane.showMessageDialog(null, "Επιστροφή στο κεντρικό μενού.");
                return; 
            }

            // Αν πάτησε OK αφήνοντας το πεδίο κενό
            if (input.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Παρακαλώ εισάγετε ένα έγκυρο γράμμα!", "Λάθος Εισαγωγή", JOptionPane.WARNING_MESSAGE);
                continue;
            }

            char guess = input.toUpperCase().charAt(0);

            // Προστασία από αριθμούς ή σύμβολα
            if (!Character.isLetter(guess)) {
                JOptionPane.showMessageDialog(null, "Μη έγκυρος χαρακτήρας. Εισάγετε μόνο γράμματα.", "Λάθος Εισαγωγή", JOptionPane.WARNING_MESSAGE);
                continue;
            }

            // Αν η μαντεψιά είναι σωστή, ελέγχουμε αν αποκάλυψε όλη τη λέξη
            if (update(guess)) {
                if (guessedWord.equals(secretWord)) {
                    gameWin();
                    return; 
                }
            } else {
                remainingGuesses--;
                JOptionPane.showMessageDialog(null, "Το γράμμα " + guess + " δεν υπάρχει στη λέξη!", "Λάθος Μαντεψιά", JOptionPane.ERROR_MESSAGE);
            }
        }
        
        // Αν τελειώσει το loop και έχει ακόμα βγει, σημαίνει ότι έχασε
        handleGameLoss();
    }

    // Ελέγχει αν το γράμμα υπάρχει στη λέξη και "ανοίγει" τα αντίστοιχα κενά
    public boolean update(char guess) {
        boolean correctGuess = false;
        StringBuilder updatedGuessedWord = new StringBuilder();
        
        for (int i = 0; i < secretWord.length(); i++) {
            if (secretWord.charAt(i) == guess) {
                updatedGuessedWord.append(guess); // Αποκάλυψη του σωστού γράμματος
                correctGuess = true;
            } else {
                updatedGuessedWord.append(guessedWord.charAt(i)); // Διατήρηση του υπάρχοντος χαρακτήρα (_ ή γράμμα)
            }
        }
        guessedWord = updatedGuessedWord.toString();
        return correctGuess;
    }

    private void gameWin() {
        wins++;
        JOptionPane.showMessageDialog(null, "Συγχαρητήρια! Βρήκες τη λέξη: " + secretWord, "Νίκη!", JOptionPane.INFORMATION_MESSAGE);
        displayStatistics();
    }

    private void handleGameLoss() {
        losses++;
        JOptionPane.showMessageDialog(null, "Κρίμα, τελείωσαν οι ζωές. Η λέξη ήταν: " + secretWord, "Τέλος Παιχνιδιού", JOptionPane.ERROR_MESSAGE);
        displayStatistics();
    }

    private void displayStatistics() {
        String stats = "Συνολικά Παιχνίδια: " + totalGames + "\n"
                     + "Νίκες: " + wins + "\n"
                     + "Ήττες: " + losses;
        JOptionPane.showMessageDialog(null, stats, "Στατιστικά", JOptionPane.INFORMATION_MESSAGE);
    }

    // Αρχικό μενού και Επιλογές
    public void showMainMenu() {
        while (true) {
            String menuText = "ΚΕΝΤΡΙΚΟ ΜΕΝΟΥ\n\n"
                            + "- Νέο Παιχνίδι (N)\n"
                            + "- Στατιστικά (S)\n"
                            + "- Έξοδος (E)\n\n"
                            + "Επιλογή:";

            String input = JOptionPane.showInputDialog(null, menuText, "Κρεμάλα - Μενού", JOptionPane.PLAIN_MESSAGE);

            // Τερματισμός αν πατήσει Cancel
            if (input == null) {
                System.exit(0);
            }

            if (input.trim().isEmpty()) {
                continue;
            }

            char choice = input.toUpperCase().charAt(0);
            switch (choice) {
                case 'N':
                    startNewGame();
                    break;
                case 'S':
                    displayStatistics();
                    break;
                case 'E':
                    JOptionPane.showMessageDialog(null, "Ευχαριστούμε που παίξατε!");
                    System.exit(0);
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Μη έγκυρη επιλογή. Παρακαλώ εισάγετε N, S ή E.", "Λάθος", JOptionPane.WARNING_MESSAGE);
                    break;
            }
        }
    }
}