import java.io.File;
import java.io.IOException;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.io.FileWriter;

public class GameManager {

    // Create game file if it doesnt exist
    private File gameFile; 
    public GameManager (File gameFile) {
        this.gameFile = gameFile;
        createFile();
    }
   

 // method to create a file
public void createFile(){
 try{
        gameFile.createNewFile();
    } catch (IOException e) {
        System.out.println("Error creating file");
    }

}
// method to show all games listed inside the text file
public void showAllGames() {
    try {
        Scanner scanner = new Scanner(gameFile);

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            System.out.println(line);
        }
        scanner.close();
    } catch (FileNotFoundException e) {
        System.out.println("File not found");
    }
}
// method to append a game to text file
public void addGame (Game game) {
        try {
        FileWriter writer = new FileWriter(gameFile, true);

        writer.write(game.getName() + " | " 
        + game.getGenre() + " | "
        + game.getHoursPlayed() + " | "
        + (game.getCompleted() ? "Complete" : "Incomplete") + " | "
        + game.getPlatform() + "\n");
    writer.close();
    System.out.println("Game added successfully!");

    }catch (IOException e) {
        System.out.println("Error writing to file");
    }
}
// method to delete a game from text file
public void deleteGame(String gameName) {
        File tempfile = new File("temp.txt");

        try{
            Scanner scanner = new Scanner(gameFile);
            FileWriter writer = new FileWriter(tempfile);

            while (scanner.hasNextLine()){
                String line = scanner.nextLine();
                String [] parts = line.split(" \\| ");
                String currentName = parts[0].trim();

                if (!currentName.equals(gameName)) {
                    writer.write(line + "\n");
                }
            }
            scanner.close();
            writer.close();
        } catch(IOException e) {
            System.out.println("Error deleting game");
        }
        if (gameFile.delete()) {
           if (tempfile.renameTo(gameFile)) {
            System.out.println("Game deleted successfully!");
            } else {
            System.out.println("Error renaming temp file");
            }
        } else {
            System.out.println("Error deleting original file");
        }
    }

// end of class manager
}

