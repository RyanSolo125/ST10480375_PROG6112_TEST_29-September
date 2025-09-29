import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        String[] stadium = {"Kingsmead", "St Georges", "Wanderers"};
        String[] players = {"Jacques Kallis", "Hashim Amla", "AB De Villers"};
        int[][] runs = new int[players.length][stadium.length];


        Scanner input = new Scanner(System.in);

        //input runs

        System.out.println("SA CRICKETER APPLICATION");
        System.out.println("--------------------------------------------------------------------------------");

        for (int i = 0; i < players.length; i++) {
            for (int j = 0; j < stadium.length; j++) {
                System.out.println("Enter the number of runs scored by " + players[i] + " at " + stadium[j] + ": ");
                runs[i][j] = input.nextInt();
            }
        }

        //player runs report

        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("\nRUNS SCORED REPORT\n");
        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("                                                                                ");

        for (int i = 0; i < players.length; i++) {
            for (int j = 0; j < stadium.length ; j++) {
               System.out.println(players[i] + " runs scored at " + stadium[j] + ": " + runs[i][j]);
            }
            System.out.println();
        }


        //total stadium runs

        System.out.println("--------------------------------------------------------------------------------");
        System.out.println("\nTotal RUNS AT STADIUMS\n");
        System.out.println("--------------------------------------------------------------------------------");

        int maxRuns = 0;
        String maxStadium = "";

        for (int i = 0; i < stadium.length; i++) {
            int total = 0;
            for (int j = 0; j < players.length; j++) {
                total += runs[i][j];
            }
            System.out.println(stadium[i] + ": " + total);
            if (total > maxRuns) {
                maxRuns = total;
                maxStadium = stadium[i];
            }
        }

        //stadium with most runs

        System.out.println("\nSTADIUM WITH THE MOST RUNS: " + maxStadium);
        System.out.println("--------------------------------------------------------------------------------");

    }
}