
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

    Scanner input = new Scanner(System.in);
        System.out.println("Enter the batsman name: ");
        String batsman = input.nextLine();
        System.out.println("Enter the stadium name: ");
        String stadium = input.nextLine();
        System.out.println("Enter the total runs scored: ");
        int totalRuns = input.nextInt();

        CricketRunsScored cric = new CricketRunsScored(batsman, stadium, totalRuns);
        cric.printReport();
    }
}