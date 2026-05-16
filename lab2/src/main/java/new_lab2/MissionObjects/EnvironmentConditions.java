/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package new_lab2.MissionObjects;

/**
 *
 * @author Ирина
 */
public class EnvironmentConditions {
    private String weather;
    private String timeOfDay;
    private String visibility;
    private double cursedEnergyDensity;
    
    public EnvironmentConditions() {
    }

    public String getWeather() {
        return weather;
    }

    public void setWeather(String weather) {
        this.weather = weather;
    }

    public String getTimeOfDay() {
        return timeOfDay;
    }

    public void setTimeOfDay(String timeOfDay) {
        this.timeOfDay = timeOfDay;
    }

    public String getVisibility() {
        return visibility;
    }

    public void setVisibility(String visibility) {
        this.visibility = visibility;
    }

    public double getCursedEnergyDensity() {
        return cursedEnergyDensity;
    }

    public void setCursedEnergyDensity(double cursedEnergyDensity) {
        this.cursedEnergyDensity = cursedEnergyDensity;
    }
}
