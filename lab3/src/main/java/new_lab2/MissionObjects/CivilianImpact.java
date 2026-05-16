/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package new_lab2.MissionObjects;

/**
 *
 * @author Ирина
 */
public class CivilianImpact {
    private double evacuated;
    private double injured;
    private double missing;
    private String publicExposureRisk;
    
    public CivilianImpact() {
    }

    public double getEvacuated() {
        return evacuated;
    }

    public void setEvacuated(double evacuated) {
        this.evacuated = evacuated;
    }

    public double getInjured() {
        return injured;
    }

    public void setInjured(double injured) {
        this.injured = injured;
    }

    public double getMissing() {
        return missing;
    }

    public void setMissing(double missing) {
        this.missing = missing;
    }

    public String getPublicExposureRisk() {
        return publicExposureRisk;
    }

    public void setPublicExposureRisk(String publicExposureRisk) {
        this.publicExposureRisk = publicExposureRisk;
    }
}
