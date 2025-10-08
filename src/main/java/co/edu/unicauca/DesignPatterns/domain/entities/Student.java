package co.edu.unicauca.DesignPatterns.domain.entities;

/**
 *
 * @author Valentina
 */
public class Student {
    private String id;
    private String name;
    private String program;

    public Student(String id, String name, String program) {
        this.id = id;
        this.name = name;
        this.program = program;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getProgram() { return program; }

    @Override
    public String toString() {
        return name + " (" + program + ")";
    }
}
