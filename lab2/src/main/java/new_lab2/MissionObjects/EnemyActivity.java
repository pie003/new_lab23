/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package new_lab2.MissionObjects;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 *
 * @author Ирина
 */
public class EnemyActivity {
    private String behaviorType;
    private List<String> targetPriority;
    private List<String> attackPatterns;
    private String mobility;
    private String escalationRisk;
    private List<String> countermeasuresUsed;
    
    
     public EnemyActivity() {
        this.targetPriority = new ArrayList<>();
        this.attackPatterns = new ArrayList<>();
        this.countermeasuresUsed = new ArrayList<>();
    }

    public String getBehaviorType() {
        return behaviorType;
    }

    public void setBehaviorType(String behaviorType) {
        this.behaviorType = behaviorType;
    }

    public List<String> getTargetPriority() {
        return Collections.unmodifiableList(targetPriority);
    }

    public void setTargetPriority(List<String> targetPriority) {
        this.targetPriority = (targetPriority != null) ? new ArrayList<>(targetPriority) : new ArrayList<>();
    }

    public List<String> getAttackPatterns() {
        return Collections.unmodifiableList(attackPatterns);
    }

    public void setAttackPatterns(List<String> attackPatterns) {
        this.attackPatterns = (attackPatterns != null) ? new ArrayList<>(attackPatterns) : new ArrayList<>();
    }

    public String getMobility() {
        return mobility;
    }

    public void setMobility(String mobility) {
        this.mobility = mobility;
    }

    public String getEscalationRisk() {
        return escalationRisk;
    }

    public void setEscalationRisk(String escalationRisk) {
        this.escalationRisk = escalationRisk;
    }
    
    public void setCountermeasuresUsed (List<String> countermeasuresUsed){
        this.countermeasuresUsed = (countermeasuresUsed != null) ? new ArrayList<>(countermeasuresUsed) : new ArrayList<>();
    }
    
    public List<String> getCountermeasuresUsed() {
        return Collections.unmodifiableList(countermeasuresUsed);
    }
}
