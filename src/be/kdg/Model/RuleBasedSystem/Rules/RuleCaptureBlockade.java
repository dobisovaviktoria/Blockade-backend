package be.kdg.Model.RuleBasedSystem.Rules;

import be.kdg.Model.GameSession;
import be.kdg.Model.Move;
import be.kdg.Model.RuleBasedSystem.Facts.FactValues;
import be.kdg.Model.RuleBasedSystem.Facts.FactsHandler;

/**
 *The RuleCaptureBlockade class implements a rule in a rule-based system
 * that checks for the availability of a specific condition
 * related to capturing a blockade and takes action accordingly within a game session.
 */
public class RuleCaptureBlockade extends Rule {
    @Override
    public boolean conditionRule(FactsHandler facts) {
        return facts.factAvailable(FactValues.AICANCAPTUREBLOCK);
    }

    @Override
    public boolean actionRule(FactsHandler facts, GameSession gameSession) {
        System.out.println("Capturing blockade");
        return gameSession.captureBlockade();
    }
}
