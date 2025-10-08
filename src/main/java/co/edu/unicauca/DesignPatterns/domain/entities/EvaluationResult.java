package co.edu.unicauca.DesignPatterns.domain.entities;

/**
 *
 * @author Valentina
 */
public class EvaluationResult {
    private Evaluator evaluator;
    private String comments;
    private boolean approved;

    public EvaluationResult(Evaluator evaluator, String comments, boolean approved) {
        this.evaluator = evaluator;
        this.comments = comments;
        this.approved = approved;
    }

    public Evaluator getEvaluator() { return evaluator; }
    public String getComments() { return comments; }
    public boolean isApproved() { return approved; }

    @Override
    public String toString() {
        return "EvaluationResult{" +
                "evaluator=" + evaluator.getName() +
                ", approved=" + approved +
                ", comments='" + comments + '\'' +
                '}';
    }
}