package co.edu.unicauca.DesignPatterns.domain.entities;

/**
 *
 * @author Valentina
 */
public class Project {
    private String title;
    private Student student;
    private Advisor advisor;
    private List<Evaluator> evaluators;
    private String status; // Ej: "En Evaluación", "Aprobado", "Rechazado"

    public Project(String title, Student student, Advisor advisor) {
        this.title = title;
        this.student = student;
        this.advisor = advisor;
        this.status = "Inicio";
    }

    // Getters y setters
    public String getTitle() { return title; }
    public Student getStudent() { return student; }
    public Advisor getAdvisor() { return advisor; }
    public List<Evaluator> getEvaluators() { return evaluators; }
    public String getStatus() { return status; }

    public void setEvaluators(List<Evaluator> evaluators) {
        this.evaluators = evaluators;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Project{" +
                "title='" + title + '\'' +
                ", student=" + student.getName() +
                ", advisor=" + advisor.getName() +
                ", status='" + status + '\'' +
                '}';
    }
}
