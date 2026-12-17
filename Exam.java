public class Exam {

    // attributes
    private String title;
    private int duration;
    private int passingScore;

    // empty constructor
    public Exam() {
        title = "No title";
        duration = 0;
        passingScore = 0;
    }

    // constructor with parameters
    public Exam(String title, int duration, int passingScore) {
        this.title = title;
        this.duration = duration;
        this.passingScore = passingScore;
    }

    // methods
    public boolean hasPassed(Candidate candidate) {
        return candidate.getScore() >= passingScore;
    }

    public void printInfo() {
        System.out.println("Exam: " + title + " | " + duration + " min | pass from " + passingScore + " points");
    }

    // getters and setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public int getPassingScore() {
        return passingScore;
    }

    public void setPassingScore(int passingScore) {
        this.passingScore = passingScore;
    }
}
