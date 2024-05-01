package be.kdg.Model.RuleBasedSystem;

import be.kdg.Model.GameSession;
import be.kdg.Model.Move;
import be.kdg.Model.RuleBasedSystem.Facts.FactValues;
import be.kdg.Model.RuleBasedSystem.Facts.FactsHandler;
import be.kdg.Model.RuleBasedSystem.Rules.RulesHandler;

public class InferenceEngine {
    private FactsHandler currentFacts;
    private RulesHandler currentRules;
    private boolean ruleFired;
    public InferenceEngine() {
        currentFacts = new FactsHandler();
        currentRules = new RulesHandler();
        ruleFired = false;
    }
    public void determineFacts (GameSession gameSession) {
        currentFacts.resetFacts();
        currentFacts.setFactsEvolved(false);
        // Determine which FactValues are currently present on the given board
        if (gameSession.endMoveAIPossible()) {
            currentFacts.addFact(FactValues.ENDMOVEAI);
        }
        if (gameSession.endMovePlayerPossible()) {
            currentFacts.addFact(FactValues.ENDMOVEPLAYER);
        }
        if (gameSession.otherFactPossible()) {
            currentFacts.addFact(FactValues.OTHERFACT);
        }
        if (gameSession.endWinningPositionAIPossible()) {
            currentFacts.addFact(FactValues.WINNINGPOSITIONAI);
        }
        if (gameSession.endWinningPositionPlayerPossible()) {
            currentFacts.addFact(FactValues.WINNINGPOSITIONPLAYER);
        }
        // Test code - examples - to be removed :
        currentFacts.addFact(FactValues.WINNINGPOSITIONAI);
        currentFacts.addFact(FactValues.OTHERFACT);
    }

    /**
     *   rules are ordered - stops when a rule has been fired and starts re-evaluating the rules when the facts have been changed.
     */
    public void applyRules (GameSession gameSession, Move move) {
        if (currentFacts.factsObserved()) {
            ruleFired = false;
            int i;
            do {
                currentFacts.setFactsEvolved(false);
                i = 0;
                while (i < currentRules.numberOfRules() && !ruleFired && !currentFacts.factsChanged()) {
                    if (currentRules.checkConditionRule(i, currentFacts)) {
                        ruleFired = currentRules.fireActionRule(i, currentFacts, gameSession, move);
                    }
                    i++;
                }
            } while (i < currentRules.numberOfRules() && !ruleFired);
            if (!ruleFired) {
                // Test code - to be removed!
                System.out.println("No rules were fired!!");
                gameSession.determineRandomMove(move);
            }
        } else {
            gameSession.determineRandomMove(move);
        }
    }

}