import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVRecord;

import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;

/** This is a class that is responsible for loading all of the quiz data.
  * All files are csv formatted from kaggle.com. Only team and player data have been implemented, future questions
  * will expand upon new data files. Data is loaded in ArrayLists and is stored at the class level.
  */
public class DataFileParser {
    ArrayList<Team> parseTeamData() {
        ArrayList<Team> al = new ArrayList<>();
        CSVFormat format = CSVFormat.DEFAULT.builder()
                .setHeader()
                .setSkipHeaderRecord(true)
                .get();

        try (Reader reader = Files.newBufferedReader(Paths.get("src/data/team.csv"))) {
            for (CSVRecord record : format.parse(reader)) {
                String name = record.get("nickname");
                int year = (int) Double.parseDouble(record.get("year_founded"));
                al.add(new Team(name, year));
            }
        } catch (IOException e) {
            IO.println("Error reading team csv file ");
            e.printStackTrace();
            System.exit(-1); //If the player is undrafted, they will use -1 as a response.
        }
        return al;
    }
    ArrayList<Player> parsePlayerData() {
        ArrayList<Player> al = new ArrayList<>();
        CSVFormat format = CSVFormat.DEFAULT.builder()
                .setHeader()
                .setSkipHeaderRecord(true)
                .get();

        try (Reader reader = Files.newBufferedReader(Paths.get("src/data/common_player_info.csv"))) {
            for (CSVRecord record : format.parse(reader)) {
                String flag = record.get("greatest_75_flag");
                if (flag.equals("N")) {
                    continue;
                }
                String name = record.get("display_first_last");
                String team = record.get("team_name");
                String school = record.get("school");
                int draftYear = 0;
                if (record.get("draft_year").equals("Undrafted")) {
                    draftYear = -1;
                } else {
                    draftYear = Integer.parseInt(record.get("draft_year"));
                }
                al.add(new Player(name, team, school, draftYear));
            }
        } catch (NumberFormatException | IOException e) {
            IO.println("Error reading player csv file ");
            e.printStackTrace();
            System.exit(-1);
        }
        return al;
    }
}
