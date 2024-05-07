package be.kdg.Model.RuleBasedSystem.Rules;

import be.kdg.Model.GameSession;
import be.kdg.Model.Move;
import be.kdg.Model.RuleBasedSystem.Facts.FactValues;
import be.kdg.Model.RuleBasedSystem.Facts.FactsHandler;


public class RuleEndMoveAI extends Rule {

    public RuleEndMoveAI() {
    }

    /**
     * Evaluates the condition for the end of the AI's move.
     *
     * @param facts The FactsHandler containing facts about the game state.
     * @return true if the condition for the end of the AI's move is available, otherwise false.
     */
    @Override
    public boolean conditionRule(FactsHandler facts) {
        return facts.factAvailable(FactValues.ENDMOVEAI);
    }

    /**
     * Executes the action related to the end of the AI's move.
     * If the condition for the end of the AI's move (FactValues.ENDMOVEAI) is available,
     * the end of the AI's move is determined in the provided GameSession.
     *
     * @param facts       The FactsHandler containing facts about the game state.
     * @param gameSession The current GameSession where the end of the AI's move will be determined.
     * @return true indicating that the action related to the end of the AI's move has been executed.
     */
    @Override
    public boolean actionRule(FactsHandler facts, GameSession gameSession) {
        if (facts.factAvailable(FactValues.ENDMOVEAI)) {
            gameSession.determineEndMove();
        }
        return true;
    }
}

