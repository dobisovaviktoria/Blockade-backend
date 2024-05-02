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

    public void determineFacts(GameSession gameSession) {
        currentFacts.resetFacts();
        // Determine which FactValues are currently present on the given board
        if (gameSession.endMoveAIPossible()) {
            currentFacts.addFact(FactValues.ENDMOVEAI);
        }
        if (gameSession.endMovePlayerPossible()) {
            currentFacts.addFact(FactValues.ENDMOVEPLAYER);
        }
        if (gameSession.canCapturePlayerPawn()) {
            currentFacts.addFact(FactValues.AICANCAPTUREPAWN);
        }
        /*if (gameSession.winningPositionAI()) {
            currentFacts.addFact(FactValues.WINNINGPOSITIONAI);
        }*/
        if (gameSession.canCaptureBlockade()) {
            currentFacts.addFact(FactValues.AICANCAPTUREBLOCK);
        }
    }

    /**
     * rules are ordered - stops when a rule has been fired.
     */
    public void applyRules(GameSession gameSession, Move move) {
        ruleFired = false;
        for (int i = 0; i < currentRules.numberOfRules() && !ruleFired; i++) {
            if (currentRules.checkConditionRule(i, currentFacts)) {
                ruleFired = currentRules.fireActionRule(i, currentFacts, gameSession, move);
                break;  // Exit the loop as soon as a rule fires
            }
        }

        if (!ruleFired) {
            gameSession.determineRandomMove(move);
        }
    }
}