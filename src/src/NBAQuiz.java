import java.util.Random;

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
                quizPrompt();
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
        } else {
            IO.println("Incorrect. Correct answer is " + t.getYear() + ".");
        }
    } catch (NumberFormatException e) {
        IO.println("Invalid Response.");
    }
}
void listHistory() {

}
void loadDataFiles() {
    DataFileParser dfp = new DataFileParser();
    teamData = dfp.parseTeamData();
}
void loadHistoryFile() {

}
