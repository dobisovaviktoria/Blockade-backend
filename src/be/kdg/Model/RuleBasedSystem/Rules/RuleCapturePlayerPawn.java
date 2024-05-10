package be.kdg.Model.RuleBasedSystem.Rules;

import be.kdg.Model.GameSession;
import be.kdg.Model.Move;
import be.kdg.Model.RuleBasedSystem.Facts.FactValues;
import be.kdg.Model.RuleBasedSystem.Facts.FactsHandler;

/**
 * Represents a rule within a rule-based system that captures a player's pawn based on certain conditions.
 * The conditions are evaluated using the provided FactsHandler.
 * If the condition for capturing a player's pawn (FactValues.AICANCAPTUREPAWN) is available,
 * the actionRule method is invoked, capturing the player's pawn in the given GameSession.
 */
public class RuleCapturePlayerPawn extends Rule {
    /**
     * Evaluates the condition for capturing a player's pawn.
     *
     * @param facts The FactsHandler containing facts about the game state.
     * @return true if the condition for capturing a player's pawn is available, otherwise false.
     */
    @Override
    public boolean conditionRule(FactsHandler facts) {
        return facts.factAvailable(FactValues.AICANCAPTUREPAWN);
    }

    /**
     * Executes the action of capturing a player's pawn.
     *
     * @param facts       The FactsHandler containing facts about the game state.
     * @param gameSession The current GameSession where the pawn capture will take place.
     * @return true if the player's pawn is successfully captured, otherwise false.
     */
    @Override
    public boolean actionRule(FactsHandler facts, GameSession gameSession) {
        System.out.println("Capturing player pawn");
        return gameSession.capturePlayerPawn();
    }
}

