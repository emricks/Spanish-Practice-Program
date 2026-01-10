import java.util.ArrayList;
import java.util.List;

public class Words {
    String[] List2_1_ES = {"el cine", "los géneros", "una comedia", "un dibujo animado", "una tragedia", "una película", "ciencia ficción", "terror", "aventuras", "la audiencia", "una escena", "el lugar", "el canal", "la serie", "la entrada", "el boleto", "el actor", "la actriz", "la estrella de cine", "una obra de teatro"};
    String[] List2_1_EN = {"the movie theater", "genres", "a comedy", "a cartoon", "a tragedy", "a movie", "science fiction", "horror", "adventure", "the audience", "a scene", "the place", "the channel", "the series", "the entrance ticket", "the ticket", "the actor", "the actress", "the movie star", "a play"};

    String[] ESList = {};
    String[] ENList = {};
    List<Integer> usedIndices = new ArrayList<>();
    int currentWordIndex;

    public Words(String listType) {
        switch (listType) {
            case "21":
                ESList = List2_1_ES;
                ENList = List2_1_EN;
                break;
            case "22":
                break;
            default:
                break;
        }
        currentWordIndex = (int)(Math.random()*ESList.length);
    }

    public String[] getWord() {
        do {
            currentWordIndex = (int)(Math.random() * ESList.length);
        } while (usedIndices.contains(currentWordIndex));

        usedIndices.add(currentWordIndex);
        if (usedIndices.size() == Math.min(ESList.length, 10)) {
            usedIndices.removeFirst();
        }
        String wordES = List2_1_ES[currentWordIndex];
        String wordEN = List2_1_EN[currentWordIndex];

        return new String[]{wordEN, wordES};
    }
}
