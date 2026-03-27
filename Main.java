import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
class Question {
    String question;
    String answer;
    public Question(String question, String answer) {
        this.question = question;
        this.answer = answer;
    }
}
public class Main {
    public static void main(String[] args) {
        String q1 = "Which movie is the highest grossing movie of all time?" + "(a) Avengers: Endgame (currently) (b) Avatar (c) Avatar: The Way of Water (d) Titanic ";
        String q2 = "Which movies dominated pop culture in 2019? " + "(a) The Secret Life of Pets 2, Toy Story 4, Avengers: Endgame (b) Avengers: Endgame, Toy Story 4, Joker (c) Avengers: Endgame, Joker, Star Wars: The Rise of Skywalker (d) Avengers: Endgame, Toy Story 4, Star Wars: The Rise of Skywalker";
        String q3 = "Which superhero movies of 2018 won an Oscar?" + "(a) Avengers: Infinity War and Aquaman (b) Black Panther and Aquaman (c) Black Panther and Spider-Man: Into the Spider-Verse (d) Spider-Man: Into the Spider-Verse and Aquaman";
        String q4 = "Which movie became the highest grossing movie of 2021? " + "(a) Spider-Man: No Way Home (b) Shang-Chi and the Legend of the Ten Rings (c) No Time to Die (d) The Matrix Resurrections";
        String q5 = "What year did the Avengers dominate pop culture?" + "(a) 2009 (b) 2016 (c) 2012 (d) 2015";
        String q6 = "Which fantasy franchise became a cultural phenomeon for the 2000s " + "(a) Star Wars (b) Lord of the Rings (c) Avatar (d) Harry Potter";
        String q7 = "Who played Harry Potter in the 2000s " + "(a) Rupert Grint (b) Daniel Radcliffe (c) Tobey Maguire (d) Hugh Jackman";
        String q8 = "Who played Spider-Man in the 2000s" + "(a) Hugh Jackman (b) Russell Crowe (c) Andrew Garfield (d) Tobey Maguire";
        String q9 = "Which movie of 2010 was the biggest event" + "(a) Harry Potter and the Deathly Hallows Part 1 (b) Despicable Me (c) Inception (d) Toy Story 3";
        String q10 = "Which movie is hailed as the greatest superhero movie of all time" + "(a) Avengers: Endgame (b) Logan (c) Spider-Man: Into the Spider-Verse (d) Spider-Man 2";


        Question[] questions = {
                new Question(q1, "b"),
                new Question(q2, "d"),
                new Question(q3, "c"),
                new Question(q4, "a"),
                new Question(q5, "c"),
                new Question(q6, "d"),
                new Question(q7, "b"),
                new Question(q8, "d"),
                new Question(q9, "d"),
                new Question(q10, "c"),
        };
        TakeTest(questions);
    }
    public static void TakeTest(Question[] questions) {
        int score = 0;
        Scanner keyboard = new Scanner(System.in);
        for(int i = 0; i < questions.length; i++) {
            System.out.println(questions[i].question);
            String answer = keyboard.nextLine();
            if(answer.equals(questions[i].answer)) {
                score++;
            }
        }
        System.out.println("You got " + score + "/" + questions.length);
        keyboard.close();
    }
}