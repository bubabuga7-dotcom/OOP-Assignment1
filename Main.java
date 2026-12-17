public class Main {
    public static void main(String[] args) {
        Exam exam = new Exam("Math Test", 30);
        Question q1 = new Question("2 + 2 = ?", 1);
        Question q2 = new Question("5 * 3 = ?", 2);
        Candidate c1 = new Candidate("Alice", 3);
        Candidate c2 = new Candidate("Bob", 1);

        exam.printInfo();
        q1.printInfo();
        q2.printInfo();
        c1.printInfo();
        c2.printInfo();

        c2.setScore(2);
        System.out.println(c2.getName() + " new score: " + c2.getScore());

        if (c1.getScore() > c2.getScore()) {
            System.out.println(c1.getName() + " has more points");
        } else {
            System.out.println(c2.getName() + " has more points");
        }

        if (q1.getPoints() > q2.getPoints()) {
            System.out.println("Question 1 is harder");
        } else {
            System.out.println("Question 2 is harder");
        }
    }
}
