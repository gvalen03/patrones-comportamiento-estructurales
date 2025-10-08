package edu.unicauca.patrones.template;

public abstract class ProjectEvaluator {
    public final void evaluate() {
        reviewProblem();
        reviewGoals();
        reviewScope();
        makeDecision();
    }
    protected abstract void reviewProblem();
    protected abstract void reviewGoals();
    protected abstract void reviewScope();
    protected abstract void makeDecision();
}