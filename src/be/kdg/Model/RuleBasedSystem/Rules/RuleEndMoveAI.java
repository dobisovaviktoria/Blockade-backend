package be.kdg.Model.RuleBasedSystem.Rules;

import be.kdg.Model.GameSession;
import be.kdg.Model.Move;
import be.kdg.Model.RuleBasedSystem.Facts.FactValues;
import be.kdg.Model.RuleBasedSystem.Facts.FactsHandler;

public class RuleEndMoveAI extends Rule {
    public RuleEndMoveAI() {
    }

    @Override
    public boolean conditionRule(FactsHandler facts) {
        return facts.factAvailable(FactValues.ENDMOVEAI);
    }

    @Override
    public boolean actionRule(FactsHandler facts, GameSession gameSession) {
        if (facts.factAvailable(FactValues.ENDMOVEAI)) {
            gameSession.determineEndMove();
        }
        return true;
    }
}