public class Exam {
    private String title;
    private int minutes;

    public Exam(String title, int minutes) {
        this.title = title;
        this.minutes = minutes;
    }

    public void printInfo() {
        System.out.println("Exam: " + title + " - " + minutes + " minutes");
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getMinutes() {
        return minutes;
    }

    public void setMinutes(int minutes) {
        this.minutes = minutes;
    }
}
