package co.edu.unicauca.DesignPatterns.domain.facade;

import co.edu.unicauca.DesignPatterns.domain.entities.Project;

public class PlatformFacade {
    // NUEVO: instancias de los subsistemas
    private final EvaluationSystem evaluation = new EvaluationSystem();
    private final EvaluatorsAssignment assignment = new EvaluatorsAssignment();

    /**
     * NUEVO: Fachada "real".
     * 1) Evalúa el proyecto; 2) si aprueba, intenta asignar evaluadores.
     */
    public void manageProject(Project project) {
        if (evaluation.evaluate(project)) {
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
     * ORIGINAL (lo conservamos para compatibilidad con cualquier código existente).
     * Solo imprime. No la borramos.
     */
    public void manageProject(String projectName) {
        System.out.println("Gestionando proyecto: " + projectName);
    }
}