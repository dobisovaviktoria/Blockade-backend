package be.kdg.Model.RuleBasedSystem.Rules;

import be.kdg.Model.GameSession;
import be.kdg.Model.Move;
import be.kdg.Model.RuleBasedSystem.Facts.FactsHandler;

/**
 *  Rule manages two boolean constructors that return true or false based on the conditions and action of the player.
 *
 */
public abstract class Rule {
    public abstract boolean conditionRule(FactsHandler facts);

    public abstract boolean actionRule(FactsHandler facts, GameSession board);  // returns true if the new move was determined, returns false if only the facts have been modified
}