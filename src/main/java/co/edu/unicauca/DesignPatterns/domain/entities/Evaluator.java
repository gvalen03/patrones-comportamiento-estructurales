package co.edu.unicauca.DesignPatterns.domain.entities;

/**
 *
 * @author Valentina
 */
public class Evaluator {
    private String id;
    private String name;
    private String expertiseArea;

    public Evaluator(String id, String name, String expertiseArea) {
        this.id = id;
        this.name = name;
        this.expertiseArea = expertiseArea;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getExpertiseArea() { return expertiseArea; }

    @Override
    public String toString() {
        return name + " - " + expertiseArea;
    }
}