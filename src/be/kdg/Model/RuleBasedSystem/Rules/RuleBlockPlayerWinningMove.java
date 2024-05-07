/**
 * The RuleBlockPlayerWinningMove class defines a rule within a rule-based system that
 * checks for and blocks a player's potential winning move in a game session.
 */
package be.kdg.Model.RuleBasedSystem.Rules;

import be.kdg.Model.GameSession;
import be.kdg.Model.Move;
import be.kdg.Model.RuleBasedSystem.Facts.FactValues;
import be.kdg.Model.RuleBasedSystem.Facts.FactsHandler;

public class RuleBlockPlayerWinningMove extends Rule {

    /**
     * Checks if the condition for blocking a player's potential winning move is met.
     * @param facts The FactsHandler object containing relevant facts.
     * @return True if the condition is met, otherwise false.
     */
    @Override
    public boolean conditionRule(FactsHandler facts) {
        return facts.factAvailable(FactValues.ENDMOVEPLAYER);
    }

    /**
     * Executes the action to block a player's potential winning move.
     * @param facts The FactsHandler object containing relevant facts.
     * @param gameSession The current game session.
     * @return True if the move was successfully blocked, otherwise false.
     */
    @Override
    public boolean actionRule(FactsHandler facts, GameSession gameSession) {
        System.out.println("Blocking player's potential winning move");
        return gameSession.blockPlayerWinningMove();
    }
}
