/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.unicauca.DesignPatterns.domain.adapter;
import co.edu.unicauca.DesignPatterns.domain.entities.Company;
/**
 *
 * @author Personal
 */


public interface CompanyDataProvider {
  Company getCompany();
}