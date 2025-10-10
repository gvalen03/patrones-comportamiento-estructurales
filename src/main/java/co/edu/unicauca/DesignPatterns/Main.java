package co.edu.unicauca.DesignPatterns;

import co.edu.unicauca.DesignPatterns.decorator.PriorityProject;
import co.edu.unicauca.DesignPatterns.decorator.ProjectComponent;
import co.edu.unicauca.DesignPatterns.domain.TemplateMethod.ProfessionalPracticeEvaluator;
import co.edu.unicauca.DesignPatterns.domain.TemplateMethod.ProjectEvaluator;
import co.edu.unicauca.DesignPatterns.domain.entities.Project;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE EVALUACIÓN DE PROYECTOS ===\n");

        // Crea el proyecto base
        Project baseProject = new Project(
                "Sistema de Gestión Académica",
                "Desarrollar un software que optimice los procesos de matrícula en una universidad"
        );
        System.out.println("Proyecto creado: " + baseProject.getTitle());
        System.out.println("Descripción: " + baseProject.getDescription() + "\n");

        // Evalúa el template method
        ProjectEvaluator evaluator = new ProfessionalPracticeEvaluator();
        evaluator.evaluate(baseProject);

        System.out.println("Estado del proyecto tras evaluación: " + baseProject.getStatus());
        System.out.println("Decisión final: " + baseProject.getDecision() + "\n");

        // Aplica el decorator si fue aprobado
        ProjectComponent finalProject;
        if (baseProject.getStatus() != null && baseProject.getStatus().toLowerCase().contains("aprobado")) {
            finalProject = new PriorityProject(baseProject);
            ((PriorityProject) finalProject).markAsUrgent(); // Aplica la lógica extra del decorador
            System.out.println("Proyecto marcado como de ALTA PRIORIDAD.\n");
        } else {
            finalProject = baseProject;
            System.out.println("Proyecto no prioritario.\n");
        }

        // Mostrar los resultados finales
        System.out.println("=== RESULTADOS ===");
        System.out.println("Título: " + finalProject.getTitle());
        System.out.println("Descripción: " + finalProject.getDescription());
        System.out.println("Estado final: " + baseProject.getStatus());
    }
}