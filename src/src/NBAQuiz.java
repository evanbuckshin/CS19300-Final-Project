void main() {
    loadDataFiles();
    loadHistoryFile();
    mainMenuPrompt();
}
void mainMenuPrompt() {
    boolean running = true;
    while (running) {
        try {
            int choice = Integer.parseInt(IO.readln("Welcome to NBA Quiz. What would you like to do?\n1. Play Game\n2. View History\n3. Read Instructions\nPress 0 to quit."));
            if (choice == 1) {
                quizPrompt();
            } else if (choice == 2) {
                listHistory();
            } else if (choice == 3) {
                IO.println("Welcome to NBA Quiz. This quiz is meant to strengthen your knowledge within NBA basketball. You will be given a certain number of multiple choice questions, and you will answer them by typing in '1', '2', '3' or '4'. Your score will then be calculated and given back to you. Good luck.");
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

}
void listHistory() {

}
void loadDataFiles() {

}
void loadHistoryFile() {

}
