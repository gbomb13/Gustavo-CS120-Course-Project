public class Game {
    
    //properties
    private String name;
    private String genre;
    private double hoursPlayed;
    private boolean completed;
    private String platform;
  
    //constructor
    public Game (String name, String genre, double hoursPlayed, boolean completed, String platform) {
    this.name = name;
    this.genre = genre;
    this.hoursPlayed = hoursPlayed;
    this.completed = completed;
    this.platform = platform;

    }
    //Getters and Setters
 public String getName() {
    return this.name;
 }
 public String getGenre() {
    return this.genre;
 }
 public double getHoursPlayed() {
    return this.hoursPlayed;
 }
public boolean getCompleted() {
    return this.completed; 
 }
 public String getPlatform() {
    return this.platform;
 }


 public void setName(String name) {
    this.name = name;
 }
 public void setGenre(String genre) {
    this.genre = genre;
 }
public void setHoursPlayed(double hoursPlayed) {
    this.hoursPlayed = hoursPlayed;
}
public void setCompleted(boolean completed) {
    this.completed = completed;
}
public void setPlatform(String platform) {
    this.platform = platform;
}
    //method for game information

    @Override 
    public String toString() {

        String status;

    if (this.completed == true) {
        status = "Complete";
    } else {
        status = "Incomplete";
    }

        return "Game{"
        + name + " | " 
        + genre + " | "
        + hoursPlayed + " | "
        + status + " | "
        + platform + "}";
    }

    }

