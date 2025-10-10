/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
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
