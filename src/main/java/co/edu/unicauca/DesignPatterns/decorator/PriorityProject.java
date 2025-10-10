package co.edu.unicauca.DesignPatterns.decorator;

import co.edu.unicauca.DesignPatterns.domain.entities.Project;

/**
 *
 * @author Valentina
 */
public class PriorityProject extends ProjectDecorator {

    private int priorityLevel;

    public PriorityProject(ProjectComponent project) {
        super(project);
        this.priorityLevel = 10; // prioridad máxima
    }

    @Override
    public String getDescription() {
        return project.getDescription() + " [Alta Prioridad: " + priorityLevel + "]";
    }

    public void markAsUrgent() {
        if (project instanceof Project) {
            Project p = (Project) project;
            p.setStatus("Urgente");
        }
    }

    public int getPriorityLevel() {
        return priorityLevel;
    }
}