import Model.*;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args){
        //Scanner scanner = new Scanner(System.in);

        Player freddy = new Player("Freddy", Color.RED);
        AIOpponent cpu1 = new AIOpponent(Color.GREEN);
        Player wael = new Player("Wael", Color.YELLOW);
        AIOpponent cpu2 = new AIOpponent(Color.BLUE);

        // Create a list and add the participants
        ArrayList<Participant> participants = new ArrayList<>();
        participants.add(freddy);
        participants.add(cpu1);
        participants.add(wael);
        participants.add(cpu2);

        // Create the Model.GameSession with the list of participants
        GameSession session = new GameSession(participants);
        Board board = session.getBoard();
        System.out.println(board);
        session.getPlayers().forEach(System.out::println);
        session.startGameLoop();
    }
}
