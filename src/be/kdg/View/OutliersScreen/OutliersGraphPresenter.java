package be.kdg.View.OutliersScreen;


import be.kdg.Main;
import be.kdg.View.LeaderboardScreen.LeaderboardPresenter;
import be.kdg.View.LeaderboardScreen.LeaderboardView;

import java.sql.SQLException;

public class OutliersGraphPresenter {
    private OutliersGraphView outliersGraphView;

    public OutliersGraphPresenter(OutliersGraphView outliersGraphView) {
        this.outliersGraphView = outliersGraphView;
            addEventHandlers();
    }

    private void addEventHandlers() {
        outliersGraphView.getGoBackButton().setOnAction(e -> {
            LeaderboardView leaderboardView = null;
            try {
                leaderboardView = new LeaderboardView();
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            }
            outliersGraphView.getScene().setRoot(leaderboardView);
            LeaderboardPresenter leaderboardPresenter = new LeaderboardPresenter(leaderboardView);
            leaderboardView.getScene().getWindow().setHeight(Main.screenHeight);
            leaderboardView.getScene().getWindow().setWidth(Main.screenWidth-180);
        });

    }

}