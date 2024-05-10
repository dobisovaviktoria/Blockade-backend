package be.kdg.Model.RuleBasedSystem.Facts;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * This class, FactsHandler, handles the addition and removing of facts and rules for the AI
 *
 */
public class FactsHandler {

    private List<FactValues> facts = new ArrayList<>();
    private boolean factsEvolved = false;

    public FactsHandler() {
    }

    public void addFact(FactValues fact) {
        facts.add(fact);
        factsEvolved = true;
    }

    public void removeFact(FactValues fact) {
        facts.remove(fact);
        factsEvolved = true;
    }

    public boolean factsObserved() {
        return !facts.isEmpty();
    }

    public boolean factAvailable(FactValues fact) {
        return facts.contains(fact);
    }

    public void resetFacts() {
        this.facts.clear();
        factsEvolved = true;
    }

    public boolean factsChanged() {
        return factsEvolved;
    }

    public void setFactsEvolved(Boolean newValue) {
        factsEvolved = newValue;
    }

    public List<FactValues> getFacts() {
        return facts;
    }
}
