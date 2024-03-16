package be.kdg;

import be.kdg.Model.*;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args){
        //Scanner scanner = new Scanner(System.in);

        Player freddy = new Player("Freddy", Color.RED);
        // Create a list and add the participants
        ArrayList<Participant> participants = new ArrayList<>();
        participants.add(freddy);

        // Create the be.kdg.Model.GameSession with the list of participants
        GameSession session = new GameSession(participants);
        Board board = session.getBoard();
        System.out.println(board);
        session.getPlayers().forEach(System.out::println);
        session.startGameLoop();
    }
}
