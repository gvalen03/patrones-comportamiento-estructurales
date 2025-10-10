package co.edu.unicauca.DesignPatterns.domain.TemplateMethod;

import co.edu.unicauca.DesignPatterns.domain.entities.Project;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;

/**
 *
 * @author Valentina
 */
public class ResearchProjectEvaluatorTest {

    private ResearchProjectEvaluator evaluator;
    private Project project;

    @BeforeEach
    void setUp() {
        evaluator = new ResearchProjectEvaluator();
    }

    @Test
    void testEvaluateApprovedResearchProject() {
        project = new Project(
                "Análisis de datos para el diagnóstico médico",
                "Estudio de métodos de investigación basados en inteligencia artificial",
                "Evaluar el desempeño de algoritmos de clasificación supervisada"
        );

        evaluator.evaluate(project);

        assertTrue(project.getDecision().toLowerCase().contains("aprobado"),
                "El proyecto de investigación debería ser aprobado si cumple con los criterios teóricos y metodológicos");
    }

    @Test
    void testEvaluateRejectedResearchProject() {
        project = new Project(
                "Investigación breve",
                "Idea sin profundidad",
                "Analizar poco"
        );

        evaluator.evaluate(project);

        assertTrue(project.getDecision().toLowerCase().contains("rechazado"),
                "El proyecto debería ser rechazado si carece de justificación o claridad metodológica");
    }

    @Test
    void testEvaluateDoesNotThrow() {
        project = new Project(
                "Proyecto genérico",
                "Investigación sobre temas aleatorios",
                "Estudiar datos aleatorios"
        );

        assertDoesNotThrow(() -> evaluator.evaluate(project),
                "El proceso de evaluación no debe lanzar excepciones");
    }
}
