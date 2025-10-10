package co.edu.unicauca.DesignPatterns.domain.entities;

import java.time.LocalDate;

/**
 *
 * @author Valentina
 */
public class Resolution {
    private String number;
    private LocalDate dateIssued;
    private String description;

    public Resolution(String number, LocalDate dateIssued, String description) {
        this.number = number;
        this.dateIssued = dateIssued;
        this.description = description;
    }

    public String getNumber() { return number; }
    public LocalDate getDateIssued() { return dateIssued; }
    public String getDescription() { return description; }

    @Override
    public String toString() {
        return "Resolution{" +
                "number='" + number + '\'' +
                ", dateIssued=" + dateIssued +
                ", description='" + description + '\'' +
                '}';
    }
}
