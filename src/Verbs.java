import java.util.*;

public class Verbs {
    List<String> wordlist;
    List<String> irrlist;

    public int currentWordIndex;
    public int num;
    List<String> usedIndices = new ArrayList<>();

    public Verbs(String listType, char tense) {
        verbLists lists = new verbLists(listType, tense);
        wordlist = lists.getWordlist();
        irrlist = lists.getIrrlist();
    }

    public String[] getWord(char tense) {
        // Ensures the same verb with the same pronoun doesn't appear too often
        do {
            currentWordIndex = (int)(Math.random() * wordlist.size());
            num = (int)(Math.random() * 6);
        } while (usedIndices.contains(""+currentWordIndex+num));
        usedIndices.add(""+currentWordIndex+num);
        if (usedIndices.size() == Math.min(wordlist.size()*6, 60)) {
            usedIndices.removeFirst();
        }

        // Gets the word and its irregularity based on the index
        String word = wordlist.get(currentWordIndex);
        String irr = !(tense == 'I' || tense == 'R') ? irrlist.get(currentWordIndex) : "placeholder";

        // Chooses the pronoun and conjugation form for the word
        String[] singular = {"Él", "Ella", "Usted"};
        String[] plural = {"Ellos", "Ellas", "Ustedes"};
        String form = switch (num) {
            case 0 -> "Yo";
            case 1 -> "Tú";
            case 2 -> singular[(int)(Math.random()*3)];
            case 3 -> "Nosotros";
            case 4 -> "Vosotros";
            case 5 -> plural[(int)(Math.random()*3)];
            default -> "Error";
        };

        // Conjugates the word and grabs the correct form
        String answer = switch (tense) {
            case 'P' -> Conjugations.conjugatePresent(word, irr)[num];
            case 'T' -> Conjugations.conjugatePreterite(word, irr)[num];
            case 'I' -> Conjugations.conjugateImperfect(word)[num];
            case 'R' -> Conjugations.conjugatePresentPerfect(word)[num];
            case 'F' -> Conjugations.conjugateFuture(word, irr)[num];
            default -> "ERROR";
        };
        return new String[]{form, word, answer};
    }
}
