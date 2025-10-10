package co.edu.unicauca.DesignPatterns.decorator;


/**
 *
 * @author Valentina
 */
public abstract class ProjectDecorator implements ProjectComponent {
    protected ProjectComponent project;

    public ProjectDecorator(ProjectComponent project) {
        this.project = project;
    }

    @Override
    public String getTitle() {
        return project.getTitle();
    }

    @Override
    public String getDescription() {
        return project.getDescription();
    }
}