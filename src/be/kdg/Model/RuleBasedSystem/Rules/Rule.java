package be.kdg.Model.RuleBasedSystem.Rules;

import be.kdg.Model.GameSession;
import be.kdg.Model.Move;
import be.kdg.Model.RuleBasedSystem.Facts.FactsHandler;

/**
 * The Rule class manages two boolean constructors that return true or false based on the conditions and actions of the player.
 */
public abstract class Rule {

    /**
     * Checks if the condition rule is satisfied.
     *
     * @param facts The facts handler containing the current facts.
     * @return True if the condition rule is satisfied, false otherwise.
     */
    public abstract boolean conditionRule(FactsHandler facts);

    /**
     * Executes the action rule based on the current facts and game session.
     *
     * @param facts The facts handler containing the current facts.
     * @param board The game session.
     * @return True if the new move was determined, false if only the facts have been modified.
     */
    public abstract boolean actionRule(FactsHandler facts, GameSession board);
}
