public class Leaderboard {
    private int ranking;

    public int getTimesWon(Player player){
        return player.getWins();
    }
    public int getTimesLost(Player player){
        return player.getLosses();
    }
    public int calculateLeaderboard(Player id){
        return(getTimesWon(id) - getTimesLost(id));
        //might need to have (player) instead of ID, come back later
    }
    public String getID(){
        return getID();
    }
    public void getName(){

    }

}
