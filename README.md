# CS19300-Final-Project
NBA Basketball Trivia

Project Goal:
I am going to build a java program that quizzes the user on basic NBA questions. It will give you questions like 'who scored more points in their career, LeBron James or Michael Jordan?' It will track your score over time and give you a score based on your answers.

MVP Scope:
* Basic question system
* Score tracking system
* Sourcing data 

Future Plans:
* Score History
* Advanced Questions

Tech Stack:
* Program language: Java
* Data storage: Comma-separated data files
* Data source: TBD, search for internet archives (Maybe basketball-reference.com)
* Libraries: Java CSV parser


# Final Project - NBA Quiz
Java quiz that gives the user a certain amount of questions and relies on user input to generate a test score.
## The Problem
Many people claim to have NBA knowledge, known commonly as "ball knowledge", without actually having it. This program is meant to truly test the user to see whether they actually know true NBA Basketball facts.

## How It Works
When the program is started, the user will be prompted to enter an input of '1', '2', or '3'. Entering '1' will send them directly to the game, where they are prompted to enter a number again to select the difficulty. The program will then enter a loop whose length is determined by the difficulty level. If the user enters the right answer, it will be marked correct. All correct or incorrect answers will count towards the final score, which will be listed in the score list. The user can then play again by selecting '1', '2' or '3'. If '2' is selected, it will show the score history. If '3' is selected, it will show the instructions. If '0' is entered, the program ends.

System diagram : https://github.com/evanbuckshin/CS19300-Final-Project/blob/e23a98d988e0a7dd4397aa1d390e7899e7ca5b8d/Final%20Project%20Flowchart.drawio

## Tech Stack
- **Language:** Java 21 (JDK 21+ required)
- **Library:** commons-codec-1.19.0.jar
- commons-csv-1.14.1.jar
- commons-io-2.20.0.jar
- **Data:** `data/team.csv` (30 nba teams + and their important information.);
  `data/common_player_info.csv` (Many different NBA players and their information such as team played for and school attended.)
- **Tools:** Git, draw.io, kaggle.com

## Setup
1. Install JDK 21 or newer and check: `java -version`
2. Clone and enter the repo:
   ```
   git clone https://github.com/evanbuckshin/CS19300-Final-Project
   cd CS19300-Final-Project
   ```
3. Compile (run from the repo root):
   ```
   javac -d src/out -cp "src/lib/*" src/src/*.java
   ```
4. Run (also from the repo root, so the `data/` paths resolve):
   ```
   java -cp "src/out:src/lib/*" NBAQuiz
   ```
   On Windows, use `;` instead of `:` in the classpath.

## Example
```
Welcome to NBA Quiz. What would you like to do?
1. Play Game
2. View History
3. Read Instructions
Press 0 to quit.
1
1. Easy Mode (5 questions)
2. Medium Mode (10 questions)
3. Hard Mode (15 questions)
1
Easy Mode selected
What team did Nate Thurmond last play for? If they are retired, what team are they most associated with?
Warriors
Correct.
What year was Bob Cousy drafted? Enter '-1' for players that went undrafted.
1962
Incorrect. Correct answer is 1950.
What year were the Rockets founded?
1960
Incorrect. Correct answer is 1967.
What year was Kawhi Leonard drafted? Enter '-1' for players that went undrafted.
2012
Incorrect. Correct answer is 2011.
What year were the Bucks founded?
1967
Incorrect. Correct answer is 1968.
Your score is: 20.00%
```

## Roadmap
- [x] Load data files from CSV
- [x] Quiz loop with scoring
- [x] Handle missing/empty data files without crashing
- [x] Save results in memory
- [ ] Save results between runs
- [ ] GUI / web interface

## Demo
[3-minute walkthrough](https://youtu.be/example)


