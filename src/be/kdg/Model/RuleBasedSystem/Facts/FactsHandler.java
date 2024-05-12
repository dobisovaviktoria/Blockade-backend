package be.kdg.Model.RuleBasedSystem.Facts;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * The FactsHandler class handles the addition and removal of facts and rules for the AI.
 */
public class FactsHandler {

    private List<FactValues> facts = new ArrayList<>();
    private boolean factsEvolved = false;

    /**
     * Constructs a new FactsHandler object.
     */
    public FactsHandler() {
    }

    /**
     * Adds a fact to the list of known facts.
     *
     * @param fact The fact to be added.
     */
    public void addFact(FactValues fact) {
        facts.add(fact);
        factsEvolved = true;
    }

    /**
     * Removes a fact from the list of known facts.
     *
     * @param fact The fact to be removed.
     */
    public void removeFact(FactValues fact) {
        facts.remove(fact);
        factsEvolved = true;
    }

    /**
     * Checks if there are observed facts.
     *
     * @return True if there are observed facts, false otherwise.
     */
    public boolean factsObserved() {
        return !facts.isEmpty();
    }

    /**
     * Checks if a given fact is available.
     *
     * @param fact The fact to be checked.
     * @return True if the fact is available, false otherwise.
     */
    public boolean factAvailable(FactValues fact) {
        return facts.contains(fact);
    }

    /**
     * Resets all facts.
     */
    public void resetFacts() {
        this.facts.clear();
        factsEvolved = true;
    }

    /**
     * Checks if facts have changed.
     *
     * @return True if facts have changed, false otherwise.
     */
    public boolean factsChanged() {
        return factsEvolved;
    }

    /**
     * Sets the flag indicating if facts have evolved.
     *
     * @param newValue The new value of the flag.
     */
    public void setFactsEvolved(Boolean newValue) {
        factsEvolved = newValue;
    }

    /**
     * Gets the list of known facts.
     *
     * @return The list of known facts.
     */
    public List<FactValues> getFacts() {
        return facts;
    }
}
