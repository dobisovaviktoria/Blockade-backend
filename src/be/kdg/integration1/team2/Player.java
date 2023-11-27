package be.kdg.integration1.team2;

import java.util.Scanner;

public class Player {
    private char player;
    private String PlayerTurn ;
    private String Leaderboard;
    public Player(char player,String PlayerTurn, String Leaderboard){
        this.player = player;
        this.PlayerTurn = PlayerTurn;
        this.Leaderboard = Leaderboard;
    }
    public String askName(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Please Enter your name:");
        String name = scanner.nextLine();
        return name;

    }
    Game game;
}
