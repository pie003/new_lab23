/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MissionBuilder;

import java.time.LocalDate;

/**
 *
 * @author Ирина
 */
public class MissionFilter {
    private LocalDate startDate;
    private LocalDate endDate;        
    private String location;          
    private String outcome;          
    private String threatLevel;       

    public MissionFilter() {
    }

    public MissionFilter(LocalDate startDate, LocalDate endDate, String location, String outcome, String threatLevel) {
        this.startDate = startDate;
        this.endDate = endDate;
        this.location = location;
        this.outcome = outcome;
        this.threatLevel = threatLevel;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getOutcome() {
        return outcome;
    }

    public void setOutcome(String outcome) {
        this.outcome = outcome;
    }

    public String getThreatLevel() {
        return threatLevel;
    }

    public void setThreatLevel(String threatLevel) {
        this.threatLevel = threatLevel;
    }

    public boolean hasFilters() {
        return startDate != null || endDate != null ||
               (location != null && !location.trim().isEmpty()) ||
               (outcome != null && !outcome.trim().isEmpty()) ||
               (threatLevel != null && !threatLevel.trim().isEmpty());
    }
}
