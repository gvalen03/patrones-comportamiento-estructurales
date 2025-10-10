package co.edu.unicauca.DesignPatterns.decorator;

import co.edu.unicauca.DesignPatterns.domain.entities.Project;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Valentina
 */
public class PriorityProjectTest {

    private Project baseProject;
    private PriorityProject priorityProject;

    @BeforeEach
    void setUp() {
        // Creamos el proyecto base que implementa ProjectComponent
        baseProject = new Project("Sistema de Inventario", "Aplicación para control de inventario");

        // Aplicamos el decorador PriorityProject
        priorityProject = new PriorityProject(baseProject);
    }

    @Test
    void testMarkAsUrgentChangesProjectStatus() {
        Project baseProject = new Project("Sistema de Gestión", "Proyecto de control académico");
        PriorityProject priorityProject = new PriorityProject(baseProject);

        priorityProject.markAsUrgent();

        assertEquals("Urgente", baseProject.getStatus(),
                "El decorador debería marcar el proyecto como 'Urgente' cuando se aplica la prioridad alta.");

        assertEquals(10, priorityProject.getPriorityLevel(),
                "El nivel de prioridad debería ser 10 para proyectos marcados como urgentes.");
    }
}
