/** This is a class that provides the fields of an NBA player.
  *
  */
public class Player {
    String name;
    String team;
    String school;
    int draftYear;

    public Player(String name, String team, String school, int draftYear) {
        this.name = name;
        this.team = team;
        this.school = school;
        this.draftYear = draftYear;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTeam() {
        return team;
    }

    public void setTeam(String team) {
        this.team = team;
    }

    public String getSchool() {
        return school;
    }

    public void setSchool(String school) {
        this.school = school;
    }

    public int getDraftYear() {
        return draftYear;
    }

    public void setDraftYear(int draftYear) {
        this.draftYear = draftYear;
    }
}
