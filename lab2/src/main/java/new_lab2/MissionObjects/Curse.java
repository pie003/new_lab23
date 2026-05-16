/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package new_lab2.MissionObjects;

/**
 *
 * @author Ирина
 */
public class Curse {
    private String name;              
    private String threatLevel;   

    public Curse() {}

    public Curse(String name, String threatLevel) {
        this.name = name;
        this.threatLevel = threatLevel;
    }

    public String getName() { 
        return name; 
    }
   
    public void setName(String name) { 
        this.name = name; 
    }

    public String getThreatLevel() { 
        return threatLevel; 
    }
    
    public void setThreatLevel(String threatLevel) { 
        this.threatLevel = threatLevel; 
    }

}
