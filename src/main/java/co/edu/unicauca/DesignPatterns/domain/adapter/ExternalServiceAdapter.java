/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.unicauca.DesignPatterns.domain.adapter;
import co.edu.unicauca.DesignPatterns.domain.entities.Company;
import org.json.JSONObject;
/**
 *
 * @author Personal
 */


/**
 * Adapter: convierte el JSON del ExternalService al tipo Company
 * que el sistema espera a través de CompanyDataProvider.
 */
public class ExternalServiceAdapter implements CompanyDataProvider {

  private final ExternalService externalService;

  public ExternalServiceAdapter(ExternalService externalService) {
    this.externalService = externalService;
  }

  public ExternalServiceAdapter() {
    this(new ExternalService());
  }

  @Override
  public Company getCompany() {
    String json = externalService.getCompanyData();
    JSONObject obj = new JSONObject(json);
    String name = obj.optString("name", "Unknown");
    return new Company(name);
  }
}