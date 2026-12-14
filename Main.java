import java.util.Scanner;
import java.io.File;

public class Main {
    /*
     template taken from blackboard, dont forget to edit a bit and make it your own
     */
    public static void main(String[] args) {
        String prompt = """
            Choose one option:
            1. Show all Games
            2. Add a Game
            3. Delete a Game
            4. Exit
        """;

        File gameFile = new File("gameLog.txt");
        GameManager gameManager = new GameManager(gameFile);
        
        Scanner scanner = new Scanner(System.in);
        while (true){
            System.out.println(prompt);
            int num = scanner.nextInt();
            scanner.nextLine();
            if (num<1 || num>4) {
                continue;
            }
            if (num==1){
                //show all
                gameManager.showAllGames();
            }else if (num==2){
                //add game
                addGame(scanner, gameManager);
            }else if (num==3){
                //delete game
                deleteGame(scanner, gameManager);
            }else{
                System.out.println("Exit...");
                break;
            }
        }
        scanner.close();
    }
  
    private static void addGame(Scanner scanner, GameManager gameManager){
            System.out.print("Enter game name: ");
            String name = scanner.nextLine();

            System.out.print("Enter game genre: ");
            String genre = scanner.nextLine();

            System.out.print("Enter hours played: ");
            double hoursPlayed = scanner.nextDouble();
            scanner.nextLine();

            System.out.print("Enter completion status (true/false): ");
            boolean completed = scanner.nextBoolean();
            scanner.nextLine();

            System.out.print("Enter game platform: ");
            String platform = scanner.nextLine();

            Game game = new Game(name, genre, hoursPlayed, completed, platform);
            gameManager.addGame(game);
    }
    private static void deleteGame(Scanner scanner, GameManager gameManager){
        System.out.print("Enter name of game to delete (case sensitive): ");
            String name = scanner.nextLine();
            gameManager.deleteGame(name);
    }

}