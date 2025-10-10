package co.edu.unicauca.DesignPatterns.domain.facade;

import co.edu.unicauca.DesignPatterns.domain.entities.Project;
/**
 *
 * @author Personal
 */
public class EvaluatorsAssignment {

    public boolean assign(Project project) {
        System.out.println("Assigning evaluators for: " + project.getTitle());
        // Demo: 80% de probabilidad de asignar evaluadores
        return Math.random() > 0.2;
    }
}