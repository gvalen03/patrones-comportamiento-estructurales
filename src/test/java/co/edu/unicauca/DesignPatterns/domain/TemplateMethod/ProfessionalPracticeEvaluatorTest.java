package co.edu.unicauca.DesignPatterns.domain.TemplateMethod;

import co.edu.unicauca.DesignPatterns.domain.entities.Project;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for ProfessionalPracticeEvaluator.
 */
public class ProfessionalPracticeEvaluatorTest {

    private ProfessionalPracticeEvaluator evaluator;
    private Project project;

    @BeforeEach
    void setUp() {
        evaluator = new ProfessionalPracticeEvaluator();
    }

    @Test
    void testEvaluateApprovedProject() {
        // Proyecto que cumple con todos los criterios
        project = new Project(
                "Automatización de procesos empresariales",
                "Desarrollar un sistema que mejore la eficiencia de una empresa",
                "Crear un sistema automatizado para la gestión empresarial"
        );

        evaluator.evaluate(project);

        assertTrue(project.getDecision().toLowerCase().contains("aprobado"),
                "El proyecto debería ser aprobado si cumple con todos los criterios");
    }

    @Test
    void testEvaluateRejectedProject() {
        // Proyecto con problema muy corto y sin metas claras
        project = new Project(
                "App",
                "Error corto",
                "Hacer algo simple"
        );

        evaluator.evaluate(project);

        assertTrue(project.getDecision().toLowerCase().contains("rechazado"),
                "El proyecto debería ser rechazado si no cumple con los criterios");
    }

    @Test
    void testEvaluateDoesNotThrow() {
        project = new Project("Prueba general", "Problema cualquiera", "Objetivo cualquiera");
        assertDoesNotThrow(() -> evaluator.evaluate(project),
                "El proceso de evaluación no debe lanzar excepciones");
    }
}