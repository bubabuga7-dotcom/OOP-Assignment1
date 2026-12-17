public class Candidate {

    // attributes
    private String name;
    private String group;
    private int score;

    // empty constructor
    public Candidate() {
        name = "Unknown";
        group = "None";
        score = 0;
    }

    // constructor with parameters
    public Candidate(String name, String group) {
        this.name = name;
        this.group = group;
        this.score = 0;
    }

    // methods
    public void addPoints(int points) {
        score = score + points;
    }

    public void printInfo() {
        System.out.println("Candidate: " + name + " | group: " + group + " | score: " + score);
    }

    // getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGroup() {
        return group;
    }

    public void setGroup(String group) {
        this.group = group;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }
}
