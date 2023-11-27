package be.kdg.integration1.team2;

import java.util.Scanner;

public class GameSession {

    public void play(){
        boolean res = true;
        System.out.println("Welcome to TicTacToe game!");
        while (res) {
            System.out.println("1. Start Game");
            System.out.println("2. Quit");
            System.out.println("3. Introduction");
            System.out.println("4. exit");
            Scanner scanner = new Scanner(System.in);
            int choose = scanner.nextInt();
            if (choose == 1)
            {
                StartGame();
                res = false;
            } else if (choose == 2) {
                Quit();
                res = false;

            } else if (choose == 3) {
                Inroduction();
                res = false;


            } else if (choose == 4) {
                res = false;

            }
        }

    };
    public void Settings(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("""
                This is the settings menu
                change name
                statics
                sound settings
                music sound  (0 1 2 3 4) 
                game sound   (0 1 2 3 4)
                friend list
                1. logout""");
        int choose = scanner.nextInt();
        if (choose == 1){
            Logout();
        }


    }
    public void Quit(){
        System.out.println("Good bye!");
    }
    public void Inroduction(){
        System.out.println("1 Login In");
        System.out.println("2 Sign Up");
        Scanner scanner = new Scanner(System.in);
        int choose = scanner.nextInt();
        if (choose == 1){
            SignUP();
        }
        if (choose == 2){
            LoginIn();

        }

    }
    public void SignUP(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("username:");
        String chooseUsername = scanner.nextLine();
        System.out.println("password:");
        String choosePassword = scanner.nextLine();
        System.out.println("repeat password:");
        String repeatPassword = scanner.nextLine();
        System.out.println("1. create");
        int create = scanner.nextInt();
        if (create == 1){
            create();
        }
    }
    public void LoginIn(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("username");
        String chooseUsername = scanner.nextLine();
        System.out.println("password");
        String choosePassword = scanner.nextLine();
        System.out.println("1. login");
        int login = scanner.nextInt();
        if (login == 1){
            create();
        }


    }
    public void create(){
        Scanner scanner = new Scanner(System.in);

        System.out.println("1. play game");
        System.out.println("2. rules");
        System.out.println("3. Leaderboard");
        System.out.println("4. commands");
        int choose = scanner.nextInt();
        if (choose == 1){
            StartGame();
        } else if (choose == 2) {
            CheckRules();

        }
        else if (choose == 3){
            SeeLeaderboard();
        }
        else if (choose == 4){
        }

    }
    public void StartGame() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("1. Start a new game");
        System.out.println("2. Load game");
        int choose = scanner.nextInt();
        if (choose == 1) {
            StartNewGame();
        } else if (choose == 2) {
            LoadGame();

        }
    }

    private void StartNewGame() {
    }

    public void CheckRules(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("""
the game is played either on an 3x3 or a 4x4 board. try to get 3 or 4 symbols in a row, 
either horizontally vertically or diagonally. it depends on the scale of the board 
you are playing on. Place your symbol in an empty cell.first give the number of the row,
after fill in the number of the column. it has to be an empty cell. when the board 
is full and nobody has 3 or 4 in a row, then it is a tie. Win as much game as you can,
and maybe one day you top the leaderboard.
1. Back """);
        int choose = scanner.nextInt();
        if (choose == 1){
            create();
        }




    }
    public void LoadGame(){

    }
    public void Logout(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("are you sure you want to logout?");
        System.out.println("1. Yes");
        System.out.println("2. No");
        int choose = scanner.nextInt();
        if (choose==1){ // close DATABASE connection
            Inroduction();
        }
        else if (choose==2){
            Settings();
        }
    }
    public void SeeLeaderboard(){
        System.out.println("""
                  Henry  7000
                  Beast  5628
                  Xenne  5200
                  Markus 4990
                  """);

    }
}
