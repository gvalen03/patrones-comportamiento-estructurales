package co.edu.unicauca.DesignPatterns.domain.TemplateMethod;

import co.edu.unicauca.DesignPatterns.domain.entities.Project;

/**
 *
 * @author Valentina
 */
public class ProfessionalPracticeEvaluator extends ProjectEvaluator {

    private boolean problemValid;
    private boolean goalsAligned;
    private boolean scopeRealistic;

    @Override
    protected void reviewProblem(Project project) {
        System.out.println("Revisando el problema del proyecto: " + project.getProblem());
        problemValid = project.getProblem() != null && project.getProblem().length() > 10;
    }

    @Override
    protected void reviewGoals(Project project) {
        String goals = project.getGoals();

        if (goals == null || goals.isBlank()) {
            System.out.println("⚠️ No se definieron metas para el proyecto.");
            project.setStatus("Rechazado");
            return;
        }

        if (goals.toLowerCase().contains("prácticas") || goals.toLowerCase().contains("investigación")) {
            System.out.println("Metas del proyecto válidas y alineadas con los objetivos institucionales.");
        } else {
            System.out.println("Las metas no cumplen con los objetivos académicos.");
            project.setStatus("Revisión requerida");
        }
    }

    @Override
    protected void reviewScope(Project project) {
        System.out.println("Verificando el alcance y la viabilidad técnica...");
        scopeRealistic = problemValid && goalsAligned; // Depende de los pasos previos
    }

    @Override
    protected void makeDecision(Project project) {
        if (problemValid && goalsAligned && scopeRealistic) {
            project.setDecision("Aprobado - Cumple con los criterios de práctica profesional");
            System.out.println("Proyecto APROBADO.");
        } else {
            project.setDecision("Rechazado - No cumple con los criterios mínimos.");
            System.out.println("    Proyecto RECHAZADO.");
        }
    }
}
