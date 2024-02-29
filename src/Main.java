import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        GameSession session = new GameSession();
        System.out.println(session.board);
        while (true){
            String command = scanner.nextLine();
            if (command.equals("exit")){
                break;
            }
            char x = command.charAt(0);
            char y = command.charAt(2);
        }
    }
}
