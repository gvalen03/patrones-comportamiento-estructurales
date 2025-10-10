package co.edu.unicauca.DesignPatterns.domain.facade;

import co.edu.unicauca.DesignPatterns.domain.entities.Project;

public class PlatformFacade {
    // instancias de los subsistemas
    private final EvaluationSystem evaluation = new EvaluationSystem();
    private final EvaluatorsAssignment assignment = new EvaluatorsAssignment();

    /**
     * Fachada "real".
     * 1) Evalúa el proyecto (devuelve una nota double).
     * 2) Si la nota es suficiente (>= 70) intenta asignar evaluadores.
     */
    public void manageProject(Project project) {
        double score = evaluation.evaluate(project);
        System.out.printf("Evaluación del proyecto '%s': %.2f%n", project.getTitle(), score);

        // Umbral de aprobación (ajustable)
        double passingThreshold = 70.0;
        boolean approved = score >= passingThreshold;

        if (approved) {
            if (assignment.assign(project)) {
                System.out.println("Project successfully evaluated and assigned.");
            } else {
                System.out.println("Project approved but no evaluators available.");
            }
        } else {
            System.out.println("Project evaluation failed.");
        }
    }

    /**
     * Versión original (solo imprime), la mantenemos para compatibilidad.
     */
    public void manageProject(String projectName) {
        System.out.println("Gestionando proyecto: " + projectName);
    }
}