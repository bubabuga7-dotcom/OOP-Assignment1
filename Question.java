public class Question {

    // attributes
    private String text;
    private String answer;
    private int points;

    // empty constructor
    public Question() {
        text = "No question";
        answer = "";
        points = 1;
    }

    // constructor with parameters
    public Question(String text, String answer, int points) {
        this.text = text;
        this.answer = answer;
        this.points = points;
    }

    // methods
    public boolean isCorrect(String userAnswer) {
        return answer.equals(userAnswer);
    }

    public void printInfo() {
        System.out.println("Question: " + text + " | answer: " + answer + " | points: " + points);
    }

    // getters and setters
    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
        this.points = points;
    }
}
