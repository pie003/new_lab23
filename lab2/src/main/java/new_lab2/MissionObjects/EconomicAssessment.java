/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package new_lab2.MissionObjects;

import java.util.Optional;

/**
 *
 * @author Ирина
 */
public class EconomicAssessment {
    private double totalDamageCost;
    private double infrastructureDamage;
    private double commercialDamage;
    private double transportDamage;
    private double recoveryEstimateDays;
    private boolean insuranceCovered;
    
    public double getTotalDamageCost() {
        return totalDamageCost;
    }

    public double getInfrastructureDamage() {
        return infrastructureDamage;
    }

    public double getCommercialDamage() {
        return commercialDamage;
    }

    public double getTransportDamage() {
        return transportDamage;
    }

    public double getRecoveryEstimateDays() {
        return recoveryEstimateDays;
    }

    public boolean isInsuranceCovered() {
        return insuranceCovered;
    }
    
    public EconomicAssessment() {}

    public void setTotalDamageCost(double totalDamageCost) {
        this.totalDamageCost = totalDamageCost;
    }

    public void setInfrastructureDamage(double infrastructureDamage) {
        this.infrastructureDamage = infrastructureDamage;
    }

    public void setCommercialDamage(double commercialDamage) {
        this.commercialDamage = commercialDamage;
    }

    public void setTransportDamage(double transportDamage) {
        this.transportDamage = transportDamage;
    }

    public void setRecoveryEstimateDays(double recoveryEstimateDays) {
        this.recoveryEstimateDays = recoveryEstimateDays;
    }

    public void setInsuranceCovered(boolean insuranceCovered) {
        this.insuranceCovered = insuranceCovered;
    }

}
