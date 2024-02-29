import java.util.LinkedList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        Player freddy = new Player("Freddy", Color.RED);
        AIOpponent cpu1 = new AIOpponent(Color.GREEN);
        Player wael = new Player("Wael", Color.YELLOW);
        AIOpponent cpu2 = new AIOpponent(Color.BLUE);

        // Create a list and add the participants
        LinkedList<Participant> participants = new LinkedList<>();
        participants.add(freddy);
        participants.add(cpu1);
        participants.add(wael);
        participants.add(cpu2);

        // Create the GameSession with the list of participants
        GameSession session = new GameSession(participants);

        session.getPlayers().forEach(System.out::println);
    }
}
