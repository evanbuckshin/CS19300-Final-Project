import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVRecord;

import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;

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
                IO.println(name + " " + year);
                al.add(new Team(name, year));
            }
        } catch (IOException e) {
            System.out.println("Could not read file: " + e.getMessage());
        }
        return al;
    }
}
