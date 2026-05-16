/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MissionBuilder;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import new_lab2.MissionObjects.CivilianImpact;
import new_lab2.MissionObjects.Curse;
import new_lab2.MissionObjects.EconomicAssessment;
import new_lab2.MissionObjects.EnemyActivity;
import new_lab2.MissionObjects.EnvironmentConditions;
import new_lab2.MissionObjects.Mission;
import new_lab2.MissionObjects.OperationTimeLine;
import new_lab2.MissionObjects.Sorcerer;
import new_lab2.MissionObjects.Technique;

/**
 *
 * @author Ирина
 */
public interface MissionBuilder {

    MissionBuilder withMissionId(String id);
    MissionBuilder withDate(LocalDate date);
    MissionBuilder withLocation(String location);
    MissionBuilder withOutcome(String outcome);
    MissionBuilder withCurse(Curse curse);
    
    MissionBuilder withDamageCost(double cost);
    MissionBuilder withNote(String note);
    
    MissionBuilder addSorcerer(Sorcerer sorcerer);
    MissionBuilder addTechnique(Technique technique);
    MissionBuilder addOperationTimeline(OperationTimeLine timeline);
    MissionBuilder addOperationTag(String tag);
    MissionBuilder addSupportUnit(String unit);
    MissionBuilder addRecommendation(String rec);
    MissionBuilder addArtifactRecovered(String artifact);
    MissionBuilder addEvacuationZone(String zone);
    MissionBuilder addStatusEffect(String effect);
    
    MissionBuilder withEconomicAssessment(EconomicAssessment assessment);
    MissionBuilder withCivilianImpact(CivilianImpact impact);
    MissionBuilder withEnemyActivity(EnemyActivity activity);
    MissionBuilder withEnvironmentConditions(EnvironmentConditions conditions);
    MissionBuilder withSorcerers(List<Sorcerer> sorcerers);
    MissionBuilder withTechniques(List<Technique> techniques);
    MissionBuilder withOperationTimeline(List<OperationTimeLine> timeline);
    MissionBuilder withOperationTags(List<String> tags);
    MissionBuilder withSupportUnits(List<String> supportUnits);
    MissionBuilder withRecommendations(List<String> recommendations);
    MissionBuilder withArtifactsRecovered(List<String> artifacts);
    MissionBuilder withEvacuationZones(List<String> zones);
    MissionBuilder withStatusEffects(List<String> effects);

    Mission build();
    
    static Mission buildFromMap(Map<String, Object> raw) {
        return DefaultMissionBuilder.buildFromMap(raw);
    }
}