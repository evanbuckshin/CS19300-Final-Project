import java.util.Random;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

int questionCount = 0;
int correctCount = 0;
String scoreList = "Score History:";
ArrayList<Team> teamData;
ArrayList<Player> playerData;

/** This is a main method that calls other methods to load the data files and carry out the quiz.
  * We call loadDataFiles() because we first need to load the data files, because mainMenuPrompt()
  * uses them.
  */
void main() {
    loadDataFiles();
    loadHistoryFile();
    mainMenuPrompt();
}

/** This is the main quiz game prompt that gives the user a menu of choices and allows them to play the game.
  * We need a while loop because the program must continue running unless '0' is entered in the menu option.
  * It is wrapped in a try/catch because when it needs a number it can't accept a string. Then an if/else
  * is used to match with the input of the user off the menu prompt, then sends them to the correct path.
  */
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
                    Random r = new Random();
                    int nextQuestion = r.nextInt(4);

                    switch (nextQuestion) {
                        case 0 -> teamPrompt();
                        case 1 -> playerPromptTeam();
                        case 2 -> playerPromptSchool();
                        case 3 -> playerPromptDraftYear();
                    }
                }
                double score = ((double) correctCount / (double) questionCount) * 100;

                LocalDateTime now = LocalDateTime.now();
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
                String timestamp = now.format(formatter);
                IO.println("Your score is: " + String.format("%.2f", score) + "%");

                // StringBuffer is more efficient but ok for phase 1
                scoreList = scoreList + "\n" + timestamp + " | " + String.format("%.2f", score) + "%";
            } else if (choice == 2) {
                listHistory();
            } else if (choice == 3) {
                IO.println("This quiz is meant to strengthen your knowledge within NBA basketball. You will be given a certain number of questions, \nand you will answer them by typing in the right answers. Your score will then be calculated and given back to you. \nFor teams and schools, type in the exact answers with the first letter of each word capitalized. For numbers, type in exact number. Good luck.");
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

/** This is a method that quizzes the user for team related questions.
  * It uses a random method to select a random team from the data to be quizzed on.
  * If the user input matches the correct answer, their score will increase and they will be marked correct.
  */
void teamPrompt() {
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

/** This is a method that quizzes the user for player related questions in regard to which team they played for.
  * It uses a random method to select a random player from the data to be quizzed on.
  * If the user input matches the correct answer, their score will increase and they will be marked correct.
  */
void playerPromptTeam() {
    Random r = new Random();
    int n = r.nextInt(playerData.size());
    Player p = playerData.get(n);
    IO.println("What team did " + p.getName() + " last play for? If they are retired, what team are they most associated with?");
    try {
        String answer = IO.readln();
        if (answer.equalsIgnoreCase(p.getTeam())) {
            IO.println("Correct.");
            correctCount++;
        } else {
            IO.println("Incorrect. Correct answer is " + p.getTeam() + ".");
        }
    } catch (NumberFormatException e) {
        IO.println("Invalid Response.");
    }
}

/** This is a method that quizzes the user for player related questions in regard to which school they attended.
  * This method functions the same as playerPromptTeam(), except it prompts for a school instead of a team.
  */
void playerPromptSchool() {
    Random r = new Random();
    int n = r.nextInt(playerData.size());
    Player p = playerData.get(n);
    IO.println("What school did " + p.getName() + " attend?");
    try {
        String answer = IO.readln();
        if (answer.equalsIgnoreCase(p.getSchool())) {
            IO.println("Correct.");
            correctCount++;
        } else {
            IO.println("Incorrect. Correct answer is " + p.getSchool() + ".");
        }
    } catch (NumberFormatException e) {
        IO.println("Invalid Response.");
    }
}

/** This is a method that quizzes the user for player related questions in regard to what year they were drafted.
  * This method functions almost the same as playerPromptTeam() and playerPromptSchool(), except it prompts for
  * a year, which is an integer, so the comparison is slightly different.
  */
void playerPromptDraftYear() {
    Random r = new Random();
    int n = r.nextInt(playerData.size());
    Player p = playerData.get(n);
    IO.println("What year was " + p.getName() + " drafted? Enter '-1' for players that went undrafted."); //-1 for players undrafted because undrafted is a string in the csv file.
    try {
        int answer = Integer.parseInt(IO.readln());
        if (answer == p.getDraftYear()) {
            IO.println("Correct.");
            correctCount++;
        } else {
            IO.println("Incorrect. Correct answer is " + p.getDraftYear() + ".");
        }
    } catch (NumberFormatException e) {
        IO.println("Invalid Response.");
    }
}

/** This is a method that lists the history of the scores received during the program's runtime.
  * It is simple, as it only prints the scoreList, the String of every score received.
  */
void listHistory() {
    IO.println(scoreList);
}

/** This is a method that parses the data files used to develop questions.
  * It uses an external library to parse the csv files given.
  */
void loadDataFiles() {
    DataFileParser dfp = new DataFileParser();
    teamData = dfp.parseTeamData();
    playerData = dfp.parsePlayerData();
}

/** Intended to persist the user's score history when they exit
  * the program. The data will be stored in files. Not yet implemented.
  */
void loadHistoryFile() {

}

/** This is a method that prompts the user to choose between 5, 10 and 15 questions to be on their quiz.
  * This method is wrapped in a while loop that ensures that valid input is given. It also catches a
  * scenario where the user enters a string instead of an integer.
  */
void difficultyChoice() {
    boolean invalidInput = true;
    while (invalidInput) {
        try {
            int choice = Integer.parseInt(IO.readln("1. Easy Mode (5 questions)\n2. Medium Mode (10 questions)\n3. Hard Mode (15 questions)\n"));
            if (choice == 1) {
                IO.println("Easy Mode selected");
                questionCount = 5;
                invalidInput = false;
            } else if (choice == 2) {
                IO.println("Medium Mode selected");
                questionCount = 10;
                invalidInput = false;
            } else if (choice == 3) {
                IO.println("Hard Mode selected");
                questionCount = 15;
                invalidInput = false;
            } else {
                IO.println("Invalid Response.");
            }
        } catch (NumberFormatException e) {
            IO.println("Invalid Response.");
        }
    }
}