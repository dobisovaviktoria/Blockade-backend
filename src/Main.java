public class Main {
    public static void main(String[] args){
        GameSession session = new GameSession();
        session.board.cells[12][4].setStart(true); // set the starting position , will be labeled X
        session.checkValidMove(6, 12, 4, null);  // all the potential cell will be [], don't mess with direction parameter >_<
        System.out.println(session.board);

        Player freddy = new Player("Freddy", Color.RED);
        System.out.println(freddy);
    }
}
