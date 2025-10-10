package co.edu.unicauca.DesignPatterns.domain.entities;

import java.util.List;

/**
 *
 * @author Valentina
 */
public class Faculty {
    private String name;
    private List<Department> departments;

    public Faculty(String name) {
        this.name = name;
    }

    public String getName() { return name; }
    public List<Department> getDepartments() { return departments; }

    public void setDepartments(List<Department> departments) {
        this.departments = departments;
    }

    @Override
    public String toString() {
        return "Faculty{" +
                "name='" + name + '\'' +
                '}';
    }
}
