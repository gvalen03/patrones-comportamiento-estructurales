package co.edu.unicauca.DesignPatterns.domain.facade;

import co.edu.unicauca.DesignPatterns.domain.entities.Project;

/**
 *
 * @author Personal
 */
public class EvaluationSystem {

    public double evaluate(Project project) {
        System.out.println("Evaluating project: " + project.getTitle());
        // 70% de probabilidad de aprobar → si aprueba, devuelve entre 70 y 100; si no, entre 0 y 69
        if (Math.random() > 0.3) {
            return 70 + Math.random() * 30; // entre 70 y 100
        } else {
            return Math.random() * 70; // entre 0 y 69
        }
    }

}
