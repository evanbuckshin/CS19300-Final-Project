import java.util.Random;
int questionCount = 0;
int correctCount = 0;
String scoreList = "Score History:";
ArrayList<Team> teamData;
void main() {
    loadDataFiles();
    loadHistoryFile();
    mainMenuPrompt();
}
void mainMenuPrompt() {
    boolean running = true;
    while (running) {

        try {
            int choice = Integer.parseInt(IO.readln("Welcome to NBA Quiz. What would you like to do?\n1. Play Game\n2. View History\n3. Read Instructions\nPress 0 to quit.\n"));
            if (choice == 1) {
                correctCount = 0;
                questionCount = 0;
                difficultyChoice();
                for (int i = 0; i < questionCount; i++) {
                    quizPrompt();
                }
                double score = (double) ((double) correctCount / (double) questionCount) * 100;
                IO.println("Your score is: " + String.format("%.2f", score) + "%");
                scoreList = scoreList + "\n" + String.format("%.2f", score) + "%";
            } else if (choice == 2) {
                listHistory();
            } else if (choice == 3) {
                IO.println("This quiz is meant to strengthen your knowledge within NBA basketball. You will be given a certain number of multiple choice questions, and you will answer them by typing in '1', '2', '3' or '4'. Your score will then be calculated and given back to you. Good luck.");
            } else if (choice == 0) {
                IO.println("Goodbye.");
                running = false;
            } else {
                IO.println("Invalid response. Try again.");
            }
        } catch (NumberFormatException e) {
            IO.println("Invalid response. Try again.");
        }
    }
}
void quizPrompt() {
    Random r = new Random();
    int n = r.nextInt(teamData.size());
    Team t = teamData.get(n);
    IO.println("What year were the " + t.getName() + " founded?");
    try {
        int answer = Integer.parseInt(IO.readln());
        if (answer == t.getYear()) {
            IO.println("Correct.");
            correctCount++;
        } else {
            IO.println("Incorrect. Correct answer is " + t.getYear() + ".");
        }
    } catch (NumberFormatException e) {
        IO.println("Invalid Response.");
    }
}
void listHistory() {
    IO.println(scoreList);
}
void loadDataFiles() {
    DataFileParser dfp = new DataFileParser();
    teamData = dfp.parseTeamData();
}
void loadHistoryFile() {

}
void difficultyChoice() {
    try {
        int choice = Integer.parseInt(IO.readln("1. Easy Mode (5 questions)\n2. Medium Mode (10 questions)\n3. Hard Mode (15 questions)\n"));
        if (choice == 1) {
            IO.println("Easy Mode selected");
            questionCount = 5;
        } else if (choice == 2) {
            IO.println("Medium Mode selected");
            questionCount = 10;
        } else if (choice == 3) {
            IO.println("Hard Mode selected");
            questionCount = 15;
        } else {
            IO.println("Invalid Response.");
        }
    } catch (NumberFormatException e) {
        IO.println("Invalid Response.");
    }
}
