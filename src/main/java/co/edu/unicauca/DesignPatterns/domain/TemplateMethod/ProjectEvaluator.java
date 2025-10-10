package co.edu.unicauca.DesignPatterns.domain.TemplateMethod;

import co.edu.unicauca.DesignPatterns.domain.entities.Project;

/**
 *
 * @author Valentina
 */
public abstract class ProjectEvaluator {

    // Método plantilla. Define el flujo común del proceso
        public final void evaluate(Project project) {
        reviewProblem(project);
        reviewGoals(project);
        reviewScope(project);
        makeDecision(project);
    }

    protected abstract void reviewProblem(Project project);
    protected abstract void reviewGoals(Project project);
    protected abstract void reviewScope(Project project);
    protected abstract void makeDecision(Project project);
}