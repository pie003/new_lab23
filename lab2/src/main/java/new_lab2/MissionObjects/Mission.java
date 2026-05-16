/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package new_lab2.MissionObjects;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 *
 * @author Ирина
 */
public class Mission {
    private String missionId;             
    private LocalDate date;                
    private String location;                
    private String outcome;                  
    private double damageCost;
    private Curse curse;                      
    private List<Sorcerer> sorcerers;        
    private List<Technique> techniques;      
    private String notes;
    private EconomicAssessment economicAssessment;
    private CivilianImpact civilianImpact;
    private EnemyActivity enemyActivity;
    private EnvironmentConditions environmentConditions;
    private List<OperationTimeLine> operationTimeLine;
    private List<String> operationTags;
    private List<String> supportUnits;
    private List<String> recommendations;
    private List<String> artifactsRecovered;
    private List<String> evacuationZones;
    private List<String> statusEffects;
    
    public Mission() {
        sorcerers = new ArrayList<>();
        techniques = new ArrayList<>();
        operationTimeLine = new ArrayList<>();
        operationTags = new ArrayList<>();
        supportUnits = new ArrayList<>();
        recommendations = new ArrayList<>();
        artifactsRecovered = new ArrayList<>();
        evacuationZones = new ArrayList<>();
        statusEffects = new ArrayList<>();
    }
    
    public void setMissionId(String missionId) { 
        this.missionId = missionId; 
    }
    
    public void setDate(LocalDate date) { 
        this.date = date; 
    }
    
    public void setLocation(String location) { 
        this.location = location; 
    }
    
    public void setOutcome(String outcome) { 
        this.outcome = outcome; 
    }
    
    public void setDamageCost(double damageCost) { 
        this.damageCost = damageCost; 
    }
    
    public void setCurse(Curse curse) { 
        this.curse = curse; 
    }
    
    public void setNote(String notes) { 
        this.notes = notes; 
    }
    
    public void setEconomicAssessment(EconomicAssessment economicAssessment) { 
        this.economicAssessment = economicAssessment; 
    }
    
    public void setCivilianImpact(CivilianImpact civilianImpact) { 
        this.civilianImpact = civilianImpact; 
    }
    
    public void setEnemyActivity(EnemyActivity enemyActivity) { 
        this.enemyActivity = enemyActivity; 
    }
    
    public void setEnvironmentConditions(EnvironmentConditions environmentConditions) { 
        this.environmentConditions = environmentConditions; 
    }

    public void addSorcerer(Sorcerer sorcerer) { 
        if (sorcerer != null) sorcerers.add(sorcerer); 
    }
    
    public void addTechnique(Technique technique) { 
        if (technique != null) techniques.add(technique); 
    }
    
    public void addOperationTimeline(OperationTimeLine timeline) { 
        if (timeline != null) operationTimeLine.add(timeline); 
    }
    
    public void addOperationTag(String tag) { 
        if (tag != null) operationTags.add(tag); 
    }
    
    public void addSupportUnit(String unit) { 
        if (unit != null) supportUnits.add(unit); 
    }
    
    public void addRecommendation(String rec) { 
        if (rec != null) recommendations.add(rec); 
    }
    
    public void addArtifactRecovered(String artifact) { 
        if (artifact != null) artifactsRecovered.add(artifact); 
    }
    
    public void addEvacuationZone(String zone) { 
        if (zone != null) evacuationZones.add(zone); 
    }
    
    public void addStatusEffect(String effect) { 
        if (effect != null) statusEffects.add(effect); 
    }

    public String getMissionId() { 
        return missionId; 
    }
    
    public LocalDate getDate() { 
        return date; 
    }
    
    public String getLocation() { 
        return location; 
    }
    
    public String getOutcome() { 
        return outcome; 
    }
    
    public Curse getCurse() { 
        return curse; 
    }
    
    public Double getDamageCost() { 
        return damageCost; 
    }
    
    public List<Sorcerer> getSorcerers() { 
        return Collections.unmodifiableList(sorcerers);
    }
    
    public List<Technique> getTechniques() { 
        return Collections.unmodifiableList(techniques); 
    }
    
    public EconomicAssessment getEconomicAssessment() { 
        return economicAssessment; 
    }
    
    public CivilianImpact getCivilianImpact() { 
        return civilianImpact; 
    }
    
    public EnemyActivity getEnemyActivity() { 
        return enemyActivity; 
    }
    
    public EnvironmentConditions getEnvironmentConditions() { 
        return environmentConditions; 
    }
    
    public List<OperationTimeLine> getOperationTimeline() { 
        return Collections.unmodifiableList(operationTimeLine); 
    }
    
    public List<String> getOperationTags() { 
        return Collections.unmodifiableList(operationTags); 
    }
    
    public List<String> getSupportUnits() { 
        return Collections.unmodifiableList(supportUnits); 
    }
    
    public List<String> getRecommendations() { 
        return Collections.unmodifiableList(recommendations); 
    }
    
    public String getNotes() { 
        return notes; 
    }
    
    public List<String> getArtifactsRecovered() { 
        return Collections.unmodifiableList(artifactsRecovered); 
    }
    
    public List<String> getEvacuationZones() { 
        return Collections.unmodifiableList(evacuationZones); 
    }
    
    public List<String> getStatusEffects() {
        return Collections.unmodifiableList(statusEffects); 
    }
}
