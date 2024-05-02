package be.kdg.Model.RuleBasedSystem.Rules;

import be.kdg.Model.GameSession;
import be.kdg.Model.Move;
import be.kdg.Model.RuleBasedSystem.Facts.FactsHandler;

import java.util.ArrayList;
import java.util.List;

public class RulesHandler {

    private List<Rule> rules = new ArrayList<>();

    /**
     * Manages the rules used in the decision-making process for the AI in the game.
     * The rules are designed to respond dynamically to the current state of the game
     * by evaluating the available facts and making strategic decisions accordingly.
     * <p>
     * The rules are executed in the following priority order:
     * 1. End Game Move by AI:
     * - If the AI can finish the game, this move is executed to secure a win.
     * 2. Block Player's Winning Move:
     * - If the player has a potential move that could result in them winning the game on their next turn,
     * this rule instructs the AI to block that move if possible.
     * 3. Capture Player Pawn:
     * - If an opportunity arises where the AI can capture an opponent's pawn, this rule is applied
     * to take advantage of the situation, potentially disrupting the player's strategy.
     * 4. Capture Blockade:
     * - If the AI can capture a blockade to clear a path or create strategic advantages, this rule
     * is triggered to perform the action.
     * <p>
     * Note: Only the first applicable rule will fire during a game turn, reflecting the prioritization
     * and strategic planning necessary for the AI's gameplay.
     */
    public RulesHandler() {
        rules.add(new RuleEndMoveAI());                   // Rule to check and execute AI's game-ending move
        rules.add(new RuleBlockPlayerWinningMove());      // Rule to block player's game-ending move
        rules.add(new RuleCapturePlayerPawn());           // Rule for capturing opponent pawns
        rules.add(new RuleCaptureBlockade());             // Rule for capturing blockades to open paths
    }

    public boolean checkConditionRule(int index, FactsHandler facts) {
        return rules.get(index).conditionRule(facts);
    }

    public boolean fireActionRule(int index, FactsHandler facts, GameSession gameSession, Move move) {
        return rules.get(index).actionRule(facts, gameSession, move);
    }

    public int numberOfRules() {
        return rules.size();
    }
}