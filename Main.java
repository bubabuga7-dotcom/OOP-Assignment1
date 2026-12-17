public class Main {
    public static void main(String[] args) {

        // create objects
        Exam exam = new Exam("Math Test", 30, 3);

        Question q1 = new Question("2 + 2 = ?", "4", 1);
        Question q2 = new Question("5 * 3 = ?", "15", 2);
        Question q3 = new Question("10 - 7 = ?", "3", 1);

        Candidate alice = new Candidate("Alice", "ST-2601");
        Candidate bob = new Candidate("Bob", "ST-2601");

        // empty constructor + setters
        Candidate carol = new Candidate();
        carol.setName("Carol");
        carol.setGroup("ST-2602");

        // output objects
        exam.printInfo();
        q1.printInfo();
        q2.printInfo();
        q3.printInfo();
        System.out.println();

        // Alice answers: 4, 15, 3
        if (q1.isCorrect("4")) alice.addPoints(q1.getPoints());
        if (q2.isCorrect("15")) alice.addPoints(q2.getPoints());
        if (q3.isCorrect("3")) alice.addPoints(q3.getPoints());

        // Bob answers: 4, 12, 5
        if (q1.isCorrect("4")) bob.addPoints(q1.getPoints());
        if (q2.isCorrect("12")) bob.addPoints(q2.getPoints());
        if (q3.isCorrect("5")) bob.addPoints(q3.getPoints());

        // Carol answers: 5, 15, 3
        if (q1.isCorrect("5")) carol.addPoints(q1.getPoints());
        if (q2.isCorrect("15")) carol.addPoints(q2.getPoints());
        if (q3.isCorrect("3")) carol.addPoints(q3.getPoints());

        alice.printInfo();
        System.out.println("Passed: " + exam.hasPassed(alice));
        bob.printInfo();
        System.out.println("Passed: " + exam.hasPassed(bob));
        carol.printInfo();
        System.out.println("Passed: " + exam.hasPassed(carol));
        System.out.println();

        // compare objects
        if (alice.getScore() > bob.getScore()) {
            System.out.println(alice.getName() + " has more points than " + bob.getName());
        } else if (alice.getScore() < bob.getScore()) {
            System.out.println(bob.getName() + " has more points than " + alice.getName());
        } else {
            System.out.println(alice.getName() + " and " + bob.getName() + " have the same points");
        }

        if (q1.getPoints() == q3.getPoints()) {
            System.out.println("Question 1 and Question 3 give the same points");
        }
    }
}
