package be.kdg.Model.RuleBasedSystem.Rules;

import be.kdg.Model.GameSession;
import be.kdg.Model.Move;
import be.kdg.Model.RuleBasedSystem.Facts.FactValues;
import be.kdg.Model.RuleBasedSystem.Facts.FactsHandler;

public class RuleCaptureBlockade extends Rule {
    @Override
    public boolean conditionRule(FactsHandler facts) {
        return facts.factAvailable(FactValues.AICANCAPTUREBLOCK);
    }

    @Override
    public boolean actionRule(FactsHandler facts, GameSession gameSession, Move move) {
        System.out.println("Capturing blockade");
        return gameSession.captureBlockade(move);
    }
}
