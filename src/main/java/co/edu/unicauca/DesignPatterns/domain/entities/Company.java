/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.unicauca.DesignPatterns.domain.entities;

/**
 *
 * @author Personal
 */
public class Company {
  private final String name;

  public Company(String name) { this.name = name; }

  public String getName() { return name; }

  @Override
  public String toString() { return name; }
}