package be.kdg.integration1.team2;

import java.util.Scanner;

import static be.kdg.integration1.team2.Board.checkwin;

public class GameSession {

    public void play() {
        boolean res = true;
        System.out.println("Welcome to TicTacToe game!");
        while (res) {
            System.out.println("1. Introduction");
            System.out.println("2. Exit");
            System.out.println("choose 1 or 2");
            Scanner scanner = new Scanner(System.in);
            int choose = scanner.nextInt();
            if (choose == 1) {
                introduction();
                res = false;
            } else if (choose == 2) {
                exit();
                res = false;

            }

        }
    }

    public void exit(){
        System.out.println("Good bye!");

    }

    public void introduction(){
        System.out.println("1. play game");
        System.out.println("2. rules");
        System.out.println("3. Leaderboard");
        System.out.println("4. commands");
        System.out.println("5. Exit");
        System.out.println("choose 1->5");
        Scanner scanner = new Scanner(System.in);
        int choose = scanner.nextInt();
        if (choose == 1){
            StartGame();
        } else if (choose == 2) {
            checkRules();

        }
        else if (choose == 3){
            seeLeaderboard();
        }
        else if (choose == 4){
            checkcommands();
        } else if (choose == 5) {
            exit();

        }

    }
    public void StartGame() {
        Board board1 = new Board();
       boolean win = checkwin();
       while (!win){
           board1.createboard();
           System.out.println("\n\n Please select your character X or O");
           System.out.println(" Press 1 to go to the main menu");
           Scanner scanner = new Scanner(System.in);
           int choose = scanner.nextInt();
           if (choose ==1){
               exit();
           }

       }
        System.out.println("Congrats you won!");

    }


    public void checkRules(){
        System.out.println("""
the game is played either on an 3x3 or a 4x4 board. try to get 3 or 4 symbols in a row, 
either horizontally vertically or diagonally. it depends on the scale of the board 
you are playing on. Place your symbol in an empty cell.first give the number of the row,
after fill in the number of the column. it has to be an empty cell. when the board 
is full and nobody has 3 or 4 in a row, then it is a tie. Win as much game as you can,
and maybe one day you top the leaderboard.
-Press 1 to go back """);
        Scanner scanner = new Scanner(System.in);
        int choose = scanner.nextInt();
        if (choose == 1){
            introduction();
        }




    }
    public void loadGame(){

    }

    public void seeLeaderboard() {
        System.out.println("""
                Henry  7000
                Beast  5628
                Xenne  5200
                Markus 4990
                -Press 1 to go back
                """);
        Scanner scanner = new Scanner(System.in);
        int choose = scanner.nextInt();
        if (choose == 1) {
            introduction();


        }
    }
    public void checkcommands(){
        System.out.println("""
                Introduction --> go to the menu page
                rules        --> to check the rules
                leaderboard  --> to display the leaderboard
                commands     --> to see the commands
                exit         --> to exit the game
                go back      --> to go back one step
                -Press 1 to go back""");
        Scanner scanner = new Scanner(System.in);
        int choose = scanner.nextInt();
        if (choose == 1){
            introduction();
        }

    }
}
