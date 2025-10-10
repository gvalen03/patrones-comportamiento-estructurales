package co.edu.unicauca.DesignPatterns.domain.entities;

import co.edu.unicauca.DesignPatterns.decorator.ProjectComponent;

/**
 *
 * @author Valentina
 */
public class Project implements ProjectComponent{
    private String title;
    private String problem;
    private String goals;
    private String status;
    private boolean evaluated;
    private String decision;
    String description;

    public Project(String title, String problem, String goals) {
        this.title = title;
        this.problem = problem;
        this.goals = goals;
        this.evaluated = false;
    }
    
        public Project(String title, String description) {
        this.title = title;
        this.description = description;
    }

    // --- Getters y Setters ---

    @Override
    public String getTitle() {
        return title;
    }

    public String getProblem() {
        return problem;
    }

    public String getGoals() {
        return goals;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
        this.decision = status;
        this.evaluated = true;
    }

    public boolean isEvaluated() {
        return evaluated;
    }

    public String getDecision() {
        return decision;
    }

    public void setDecision(String decision) {
        this.decision = decision;
        this.evaluated = true;
    }
    
    @Override
    public String getDescription() {
        return description;
    }
}
