package co.edu.unicauca.DesignPatterns.domain.entities;

/**
 *
 * @author Valentina
 */
public class Advisor {
    private String id;
    private String name;
    private String department;

    public Advisor(String id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getDepartment() { return department; }

    @Override
    public String toString() {
        return name + " (" + department + ")";
    }
}
