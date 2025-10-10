/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.unicauca.DesignPatterns.domain.entities;

import java.util.List;

/**
 *
 * @author Valentina
 */
public class Department {
    private String name;
    private List<Advisor> advisors;
    private List<Evaluator> evaluators;

    public Department(String name) {
        this.name = name;
    }

    public String getName() { return name; }
    public List<Advisor> getAdvisors() { return advisors; }
    public List<Evaluator> getEvaluators() { return evaluators; }

    public void setAdvisors(List<Advisor> advisors) {
        this.advisors = advisors;
    }

    public void setEvaluators(List<Evaluator> evaluators) {
        this.evaluators = evaluators;
    }

    @Override
    public String toString() {
        return "Department{" +
                "name='" + name + '\'' +
                '}';
    }
}
