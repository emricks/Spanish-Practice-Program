import java.util.*;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        double points = 0;
        int counter;
        Scanner input = new Scanner(System.in);

        System.out.println("Choose an activity. (more yet to be added)");
        System.out.println("C - Verb conjugation");

        if (input.nextLine().contains("C")) {
            // Asks which verb list to study
            String list;
            while (true) {
                System.out.println();
                System.out.println("Which verb list?");
                System.out.println("C20 - 20 most common verbs");
                System.out.println("C40 - 40 most common verbs");
                System.out.println("C60 - 60 most common verbs");
                System.out.println("C80 - 80 most common verbs");
                System.out.println("C100 - 100 most common verbs");
                System.out.println("Reg - Regulars");
                System.out.println("Irr - Irregulars");
                list = input.nextLine();
                if (list.equals("C20")||list.equals("C40")||list.equals("C60")||list.equals("C80")||list.equals("C100")||list.equals("Reg")||list.equals("Irr")) {
                    break;
                } else {
                    System.out.println("Invalid input. Please try again.");
                }
            }

            char tense = askTense();

            // makes a new quiz given the verb list and tense
            Verbs quiz = new Verbs(list, tense);
            System.out.println("How many verbs do you want to conjugate?");
            counter = input.nextInt();
            input.nextLine();
            List<String[]> incorrect = new ArrayList<>();

            for (int i = 0; i < counter; i++) {

                System.out.println();
                System.out.println();
                System.out.println();

                String[] verb = quiz.getWord(tense);
                String form = verb[0];
                String word = verb[1];
                String answer = verb[2];
                System.out.println(form+" "+word);
                String submission = input.nextLine();
                if (submission.trim().equals(answer)) {
                    System.out.println("Correct!");
                    points++;
                } else {
                    incorrect.add(verb);
                    System.out.println("Wrong!");
                    System.out.println();
                    System.out.println("Correct Answer: " + answer);
                    System.out.println();
                    Thread.sleep(1000);
                    for (int j = 0; j < 3; j++) {
                        System.out.println(3-j);
                        Thread.sleep(1000);
                    }
                }
            }
            System.out.println();
            System.out.println();
            System.out.println();
            if (!incorrect.isEmpty()) {
                System.out.println("REDEMPTION: Re-answer questions you got wrong before for half points!");
                Thread.sleep(3000);
                for (String[] verb : incorrect) {
                    System.out.println();
                    System.out.println();
                    System.out.println();
                    String form = verb[0];
                    String word = verb[1];
                    String answer = verb[2];
                    System.out.println(form + " " + word);
                    String submission = input.nextLine();
                    if (submission.trim().equals(answer)) {
                        System.out.println("Correct!");
                        points += 0.5;
                    } else {
                        System.out.println("Wrong!");
                    }
                }
            }

            finishQuiz(points, counter);

        } else {
            System.out.println("Not Finished ;)");
            System.exit(0);
            System.out.println("Which word list?");
            System.out.println("21 - List 2.1");
            Words quiz = new Words(input.nextLine());

            System.out.println("How many words do you want to translate?");
            counter = input.nextInt();


            String[] current = quiz.getWord();
            List<String[]> incorrect = new ArrayList<>();
            System.out.println("Translate the words from english to spanish.");
            Thread.sleep(2000);
            input.nextLine();
            for (int i = 0; i < counter; i++) {
                System.out.println();
                System.out.println();
                System.out.println();
                System.out.println(current[0]);
                if (input.nextLine().trim().contains(current[1])) {
                    System.out.println("Correct!");
                    points++;
                } else {
                    incorrect.add(current);
                    System.out.println("Wrong!");
                    System.out.println("Correct Answer: " + current[1]);
                    Thread.sleep(1000);
                    for (int j = 0; j < 3; j++) {
                        System.out.println(3-j);
                        Thread.sleep(1000);
                    }
                }
            }
            if (!incorrect.isEmpty()) {
                System.out.println("REDEMPTION: Answer questions you got wrong before for half points!");
                for (String[] redemption : incorrect) {
                    System.out.println();
                    System.out.println();
                    System.out.println();
                    System.out.println(redemption[0]);
                    String submission = input.nextLine();
                    if (submission.trim().equals(redemption[1])) {
                        System.out.println("Correct!");
                        points += 0.5;
                    } else {
                        System.out.println("Wrong!");
                        System.out.println("Correct Answer: " + redemption[1]);
                    }
                }
            }

            finishQuiz(points, counter);
        }
    }

    private static void finishQuiz(double points, int counter) {
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println("You answered " + points + " questions out of " + counter + " correctly! ("+Math.round(100.0*points/counter)+"%)");
        if (points == counter) {
            System.out.println("Congratulations! You got a perfect score!");
        } else if (points >= counter*0.95) {
            System.out.println("Almost perfect!");
        } else if (points >= counter*0.8) {
            System.out.println("Great job!");
        } else if (points >= counter*0.6) {
            System.out.println("Keep practicing!");
        } else if (points >= counter*0.4) {
            System.out.println("Better luck next time!");
        } else if (points >= counter*0.2) {
            System.out.println("Try practicing a different list, or at a different time!");
        } else if (points >= counter*0.05) {
            System.out.println("Please do better");
        } else if (points > 0) {
            System.out.println("Come on, it can't be THAT hard...");
        } else if (points == 0) {
            System.out.println("Congratulations! You are super good at being wrong!");
        }
    }

    public static char askTense() {
        Scanner tense = new Scanner(System.in);
        System.out.println("Which tense?");
        System.out.println("P - Present");
        System.out.println("T - Preterite");
        System.out.println("I - Imperfect");
        System.out.println("R - Present perfect");
        System.out.println("F - Future");
        return tense.nextLine().charAt(0);
    }
}