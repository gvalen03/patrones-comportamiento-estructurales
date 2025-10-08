package co.edu.unicauca.DesignPatterns.decorator;

public class Project {
    private String title;
    public Project(String title) {
        this.title = title;
    }
    public String getTitle() {
        return title;
    }
    public String getDescription() {
        return title;
    }
}