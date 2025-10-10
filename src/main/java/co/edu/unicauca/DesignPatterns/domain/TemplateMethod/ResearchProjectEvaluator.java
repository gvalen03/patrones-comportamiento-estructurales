package co.edu.unicauca.DesignPatterns.domain.TemplateMethod;

import co.edu.unicauca.DesignPatterns.domain.entities.Project;

/**
 *
 * @author Valentina
 */
public class ResearchProjectEvaluator extends ProjectEvaluator {

    private boolean theoreticalJustification;
    private boolean clearGoals;
    private boolean properMethodology;

    @Override
    protected void reviewProblem(Project project) {
        System.out.println("Analizando el problema de investigación...");
        theoreticalJustification = project.getProblem().toLowerCase().contains("investigación")
                || project.getProblem().toLowerCase().contains("estudio")
                || project.getProblem().toLowerCase().contains("análisis");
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
        System.out.println("Revisando la metodología propuesta...");
        properMethodology = theoreticalJustification && clearGoals;
    }

    @Override
    protected void makeDecision(Project project) {
        if (theoreticalJustification && clearGoals && properMethodology) {
            project.setDecision("Aprobado - Investigación sólida y bien estructurada");
            System.out.println("Proyecto de investigación APROBADO.");
        } else {
            project.setDecision("Rechazado - Falta justificación teórica o claridad metodológica.");
            System.out.println("Proyecto de investigación RECHAZADO.");
        }
    }
}
