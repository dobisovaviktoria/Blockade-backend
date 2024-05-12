package be.kdg.Model.RuleBasedSystem;

import be.kdg.Model.GameSession;
import be.kdg.Model.RuleBasedSystem.Facts.FactValues;
import be.kdg.Model.RuleBasedSystem.Facts.FactsHandler;
import be.kdg.Model.RuleBasedSystem.Rules.RulesHandler;

/**
 * This class acts as a code that applies logical rules to the knowledge base to deduce new information
 */
public class InferenceEngine {
    private FactsHandler currentFacts;
    private RulesHandler currentRules;
    private boolean ruleFired;

    public InferenceEngine() {
        currentFacts = new FactsHandler();
        currentRules = new RulesHandler();
        ruleFired = false;
    }

    /**
     *  Determine which FactValues are currently present on the given board
     */
    public void determineFacts(GameSession gameSession) {
        currentFacts.resetFacts();
        currentFacts.setFactsEvolved(false);
        // Determine which FactValues are currently present
        if (gameSession.endMoveAIPossible()) {
            currentFacts.addFact(FactValues.ENDMOVEAI);
            System.out.println("End Move AI");
        }
        if (gameSession.endMovePlayerPossible()) {
            currentFacts.addFact(FactValues.ENDMOVEPLAYER);
            System.out.println("End Move Player Possible");
        }
        if (gameSession.canCapturePlayerPawn()) {
            currentFacts.addFact(FactValues.AICANCAPTUREPAWN);
            System.out.println("AI Can Capture Player Pawn");
        }
        /*if (gameSession.winningPositionAI()) {
            currentFacts.addFact(FactValues.WINNINGPOSITIONAI);
        }*/
        if (gameSession.canCaptureBlockade()) {
            currentFacts.addFact(FactValues.AICANCAPTUREBLOCK);
            System.out.println("AI Can Capture Block");
        }
        System.out.println(currentFacts.getFacts());
    }

    /**
     * rules are ordered - stops when a rule has been fired.
     */
    public void applyRules(GameSession gameSession) {
        ruleFired = false;
        for (int i = 0; i < currentRules.numberOfRules() && !ruleFired; i++) {
            if (currentRules.checkConditionRule(i, currentFacts)) {
                ruleFired = currentRules.fireActionRule(i, currentFacts, gameSession);
                break;  // Exit the loop as soon as a rule fires
            }
        }

        if (!ruleFired) {
            System.out.println("random move");
            gameSession.determineRandomMove();
        }
    }
}