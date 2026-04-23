package org.example.week13lab1;
public class Flashcard {
    private String question;
    private String answer;

    public Flashcard(String question, String answer) {
        this.question = question;
        this.answer = answer;
    }

    public String getQuestion()  {  return question;  }
    public String getAnswer()    {  return answer;    }

    public static final String QUESTION_STYLE = "-fx-background-color: lightblue; -fx-padding: 20;";
    public static final String ANSWER_STYLE = "-fx-background-color: lightgreen; -fx-padding: 20;";
}