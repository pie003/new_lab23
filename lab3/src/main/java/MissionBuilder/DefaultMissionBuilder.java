/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MissionBuilder;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collections;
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
public class DefaultMissionBuilder implements MissionBuilder{
    
    public DefaultMissionBuilder() {}
    
    private String missionId;
    private LocalDate date;
    private String location;
    private String outcome;
    private Curse curse;
    private double damageCost;
    private String notes;
    private final List<Sorcerer> sorcerers = new ArrayList<>();
    private final List<Technique> techniques = new ArrayList<>();
    private final List<OperationTimeLine> operationTimeLine = new ArrayList<>();
    private final List<String> operationTags = new ArrayList<>();
    private final List<String> supportUnits = new ArrayList<>();
    private final List<String> recommendations = new ArrayList<>();
    private final List<String> artifactsRecovered = new ArrayList<>();
    private final List<String> evacuationZones = new ArrayList<>();
    private final List<String> statusEffects = new ArrayList<>();
    private EconomicAssessment economicAssessment;
    private CivilianImpact civilianImpact;
    private EnemyActivity enemyActivity;
    private EnvironmentConditions environmentConditions;
    
    public static Mission buildFromMap(Map<String, Object> raw) {
        DefaultMissionBuilder builder = new DefaultMissionBuilder();

        extractMissionId(raw, builder);
        extractDate(raw, builder);
        extractLocation(raw, builder);
        extractOutcome(raw, builder);
        extractDamageCost(raw, builder);
        extractNotes(raw, builder);

        extractCurse(raw, builder);
        extractEconomicAssessment(raw, builder);
        extractCivilianImpact(raw, builder);
        extractEnemyActivity(raw, builder);
        extractEnvironmentConditions(raw, builder);

        extractSorcerers(raw, builder);
        extractTechniques(raw, builder);
        extractOperationTimeline(raw, builder);

        extractOperationTags(raw, builder);
        extractSupportUnits(raw, builder);
        extractRecommendations(raw, builder);
        extractArtifactsRecovered(raw, builder);
        extractEvacuationZones(raw, builder);
        extractStatusEffects(raw, builder);

        return builder.build();
    }
    
    private static void extractMissionId(Map<String, Object> raw, DefaultMissionBuilder builder) {
        if (raw.containsKey("missionId")) {
            Object value = raw.get("missionId");
            if (value instanceof String) {
                builder.withMissionId((String) value);
            }
        }
    }
    
    private static void extractDate(Map<String, Object> raw, DefaultMissionBuilder builder) {
        if (raw.containsKey("date")) {
            Object value = raw.get("date");
            if (value instanceof LocalDate) {
                builder.withDate((LocalDate) value);
            } else if (value instanceof String) {
                builder.withDate(LocalDate.parse((String) value));
            } else if (value instanceof java.util.Date) {
                java.util.Date date = (java.util.Date) value;
                builder.withDate(date.toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDate());
            }
        }
    }
    
    private static void extractLocation(Map<String, Object> raw, DefaultMissionBuilder builder) {
        if (raw.containsKey("location")) {
            Object value = raw.get("location");
            if (value instanceof String) {
                builder.withLocation((String) value);
            }
        }
    }
    
    private static void extractOutcome(Map<String, Object> raw, DefaultMissionBuilder builder) {
        if (raw.containsKey("outcome")) {
            Object value = raw.get("outcome");
            if (value instanceof String) {
                builder.withOutcome((String) value);
            }
        }
    }
    
    private static void extractDamageCost(Map<String, Object> raw, DefaultMissionBuilder builder) {
        if (raw.containsKey("damageCost")) {
            Object value = raw.get("damageCost");
            if (value instanceof Number) {
                builder.withDamageCost(((Number) value).doubleValue());
            } else if (value instanceof String) {
                builder.withDamageCost(Double.parseDouble((String) value));
            }
        }
    }
    
    private static void extractNotes(Map<String, Object> raw, DefaultMissionBuilder builder) {
        String noteValue = null;
        Object notesObj = raw.get("notes");
        if (notesObj == null) {
            notesObj = raw.get("notes");
        }
        if (notesObj instanceof String) {
            noteValue = (String) notesObj;
        } else if (notesObj instanceof List) {
            List<?> list = (List<?>) notesObj;
            if (!list.isEmpty() && list.get(0) instanceof String) {
                noteValue = (String) list.get(0);
            }
        }
        if (noteValue != null && !noteValue.isEmpty()) {
            builder.withNote(noteValue);
        }
    }
    
    private static void extractCurse(Map<String, Object> raw, DefaultMissionBuilder builder) {
        if (raw.containsKey("curse")) {
            Object obj = raw.get("curse");
            if (obj instanceof Map) {
                Map<?, ?> curseMap = (Map<?, ?>) obj;
                Curse curse = new Curse();
                if (curseMap.containsKey("name")) {
                    curse.setName((String) curseMap.get("name"));
                }
                if (curseMap.containsKey("threatLevel")) {
                    curse.setThreatLevel((String) curseMap.get("threatLevel"));
                }
                builder.withCurse(curse);
            }
        }
    }
    
     private static void extractEconomicAssessment(Map<String, Object> raw, DefaultMissionBuilder builder) {
        if (raw.containsKey("economicAssessment")) {
            Object obj = raw.get("economicAssessment");
            if (obj instanceof Map) {
                Map<?, ?> map = (Map<?, ?>) obj;
                EconomicAssessment ea = new EconomicAssessment();

                if (map.containsKey("totalDamageCost")) {
                    Object v = map.get("totalDamageCost");
                    if (v instanceof Number) ea.setTotalDamageCost(((Number) v).doubleValue());
                    else if (v instanceof String) ea.setTotalDamageCost(Double.parseDouble((String) v));
                }

                if (map.containsKey("infrastructureDamage")) {
                    Object v = map.get("infrastructureDamage");
                    if (v instanceof Number) ea.setInfrastructureDamage(((Number) v).doubleValue());
                    else if (v instanceof String) ea.setInfrastructureDamage(Double.parseDouble((String) v));
                }

                if (map.containsKey("commercialDamage")) {
                    Object v = map.get("commercialDamage");
                    if (v instanceof Number) ea.setCommercialDamage(((Number) v).doubleValue());
                    else if (v instanceof String) ea.setCommercialDamage(Double.parseDouble((String) v));
                }

                if (map.containsKey("transportDamage")) {
                    Object v = map.get("transportDamage");
                    if (v instanceof Number) ea.setTransportDamage(((Number) v).doubleValue());
                    else if (v instanceof String) ea.setTransportDamage(Double.parseDouble((String) v));
                }

                if (map.containsKey("recoveryEstimateDays")) {
                    Object v = map.get("recoveryEstimateDays");
                    if (v instanceof Number) ea.setRecoveryEstimateDays(((Number) v).doubleValue());
                    else if (v instanceof String) ea.setRecoveryEstimateDays(Double.parseDouble((String) v));
                }

                if (map.containsKey("insuranceCovered")) {
                    Object ins = map.get("insuranceCovered");
                    if (ins instanceof Boolean) ea.setInsuranceCovered((Boolean) ins);
                    else if (ins instanceof String) ea.setInsuranceCovered(Boolean.parseBoolean((String) ins));
                }
                builder.withEconomicAssessment(ea);
            }
        }
    }
    
    private static void extractCivilianImpact(Map<String, Object> raw, DefaultMissionBuilder builder) {
        if (raw.containsKey("civilianImpact")) {
            Object obj = raw.get("civilianImpact");
            if (obj instanceof Map) {
                Map<?, ?> map = (Map<?, ?>) obj;
                CivilianImpact ci = new CivilianImpact();
                if (map.containsKey("evacuated")) {
                    Object v = map.get("evacuated");
                    if (v instanceof Number) ci.setEvacuated(((Number) v).doubleValue());
                    else if (v instanceof String) ci.setEvacuated(Double.parseDouble((String) v));
                }
                if (map.containsKey("injured")) {
                    Object v = map.get("injured");
                    if (v instanceof Number) ci.setInjured(((Number) v).doubleValue());
                    else if (v instanceof String) ci.setInjured(Double.parseDouble((String) v));
                }
                if (map.containsKey("missing")) {
                    Object v = map.get("missing");
                    if (v instanceof Number) ci.setMissing(((Number) v).doubleValue());
                    else if (v instanceof String) ci.setMissing(Double.parseDouble((String) v));
                }
                if (map.containsKey("publicExposureRisk")) {
                    Object risk = map.get("publicExposureRisk");
                    if (risk instanceof String) ci.setPublicExposureRisk((String) risk);
                }
                builder.withCivilianImpact(ci);
            }
        }
    }
    
    private static void extractEnemyActivity(Map<String, Object> raw, DefaultMissionBuilder builder) {
        if (raw.containsKey("enemyActivity")) {
            Object obj = raw.get("enemyActivity");
            if (obj instanceof Map) {
                Map<?, ?> map = (Map<?, ?>) obj;
                EnemyActivity ea = new EnemyActivity();
                if (map.containsKey("behaviorType")) ea.setBehaviorType((String) map.get("behaviorType"));
                if (map.containsKey("targetPriority")) {
                    Object value = map.get("targetPriority");
                    if (value instanceof List) {
                        ea.setTargetPriority((List<String>) value);
                    } else if (value instanceof String) {
                        ea.setTargetPriority(Collections.singletonList((String) value));
                    }
                }
                if (map.containsKey("attackPatterns") && map.get("attackPatterns") instanceof List) {
                    Object value = map.get("attackPatterns");
                    if (value instanceof List) {
                        ea.setAttackPatterns((List<String>) value);
                    } else if (value instanceof String) {
                        ea.setAttackPatterns(Collections.singletonList((String) value));
                    }
                }
                if (map.containsKey("mobility")) ea.setMobility((String) map.get("mobility"));
                if (map.containsKey("escalationRisk")) ea.setEscalationRisk((String) map.get("escalationRisk"));
                if (map.containsKey("countermeasuresUsed")) {
                    Object value = map.get("countermeasuresUsed");
                    if (value instanceof List) {
                        ea.setCountermeasuresUsed((List<String>) value);
                    } else if (value instanceof String) {
                        ea.setCountermeasuresUsed(Collections.singletonList((String) value));
                    }
                }
                builder.withEnemyActivity(ea);
            }
        }
    }
    
    private static void extractEnvironmentConditions(Map<String, Object> raw, DefaultMissionBuilder builder) {
        if (raw.containsKey("environmentConditions")) {
            Object obj = raw.get("environmentConditions");
            if (obj instanceof Map) {
                Map<?, ?> map = (Map<?, ?>) obj;
                EnvironmentConditions ec = new EnvironmentConditions();
                if (map.containsKey("weather")) {
                    Object w = map.get("weather");
                    if (w instanceof String) ec.setWeather((String) w);
                }
                if (map.containsKey("timeOfDay")) {
                    Object tod = map.get("timeOfDay");
                    if (tod instanceof String) ec.setTimeOfDay((String) tod);
                }
                if (map.containsKey("visibility")) {
                    Object vis = map.get("visibility");
                    if (vis instanceof String) ec.setVisibility((String) vis);
                }
                if (map.containsKey("cursedEnergyDensity")) {
                    Object ced = map.get("cursedEnergyDensity");
                    if (ced instanceof Number) ec.setCursedEnergyDensity(((Number) ced).doubleValue());
                    else if (ced instanceof String) ec.setCursedEnergyDensity(Double.parseDouble((String) ced));
                }
                builder.withEnvironmentConditions(ec);
            }
        }
    }
    
    private static void extractSorcerers(Map<String, Object> raw, DefaultMissionBuilder builder) {
        if (raw.containsKey("sorcerers")) {
            Object obj = raw.get("sorcerers");
            if (obj instanceof List) {
                for (Object item : (List<?>) obj) {
                    if (item instanceof Map) {
                        Map<?, ?> sorcererMap = (Map<?, ?>) item;
                        Sorcerer s = new Sorcerer();
                        if (sorcererMap.containsKey("name")) s.setName((String) sorcererMap.get("name"));
                        if (sorcererMap.containsKey("rank")) s.setRank((String) sorcererMap.get("rank"));
                        builder.addSorcerer(s);
                    }
                }
            }
        }
    }
    
    private static void extractTechniques(Map<String, Object> raw, DefaultMissionBuilder builder) {
        if (raw.containsKey("techniques")) {
            Object obj = raw.get("techniques");
            if (obj instanceof List) {
                for (Object item : (List<?>) obj) {
                    if (item instanceof Map) {
                        Map<?, ?> techMap = (Map<?, ?>) item;
                        Technique t = new Technique();
                        if (techMap.containsKey("name")) t.setName((String) techMap.get("name"));
                        if (techMap.containsKey("type")) t.setType((String) techMap.get("type"));
                        if (techMap.containsKey("owner")) t.setOwner((String) techMap.get("owner"));
                        if (techMap.containsKey("damage")) {
                            Object dmg = techMap.get("damage");
                            if (dmg instanceof Number) t.setDamage(((Number) dmg).doubleValue());
                            else if (dmg instanceof String) t.setDamage(Double.parseDouble((String) dmg));
                        }
                        builder.addTechnique(t);
                    }
                }
            }
        }
    }
    
    private static void extractOperationTimeline(Map<String, Object> raw, DefaultMissionBuilder builder) {
        if (raw.containsKey("operationTimeLine")) {
            Object obj = raw.get("operationTimeLine");
            if (obj instanceof List) {
                for (Object item : (List<?>) obj) {
                    if (item instanceof Map) {
                        Map<?, ?> otMap = (Map<?, ?>) item;
                        OperationTimeLine ot = new OperationTimeLine();
                        if (otMap.containsKey("timestamp")) {
                            Object ts = otMap.get("timestamp");
                            if (ts instanceof LocalDateTime) ot.setTimestamp((LocalDateTime) ts);
                            else if (ts instanceof String) ot.setTimestamp(LocalDateTime.parse((String) ts));
                            else if (ts instanceof java.util.Date) {
                            java.util.Date date = (java.util.Date) ts;
                            ot.setTimestamp(date.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime());
                            }
                        }
                        if (otMap.containsKey("type")) ot.setType((String) otMap.get("type"));
                        if (otMap.containsKey("description")) ot.setDescription((String) otMap.get("description"));
                        builder.addOperationTimeline(ot);
                    }
                }
            }
        }
    }
    
    private static void extractOperationTags(Map<String, Object> raw, DefaultMissionBuilder builder) {
        if (raw.containsKey("operationTags")) {
            Object obj = raw.get("operationTags");
            if (obj instanceof List) {
                List<?> list = (List<?>) obj;
                for (Object item : list) {
                    if (item instanceof String) {
                        builder.addOperationTag((String) item);
                    }
                }
            }
        }
    }

    private static void extractSupportUnits(Map<String, Object> raw, DefaultMissionBuilder builder) {
        if (raw.containsKey("supportUnits")) {
            Object obj = raw.get("supportUnits");
            if (obj instanceof List) {
                List<?> list = (List<?>) obj;
                for (Object item : list) {
                    if (item instanceof String) {
                        builder.addSupportUnit((String) item);
                    }
                }
            }
        }
    }

    private static void extractRecommendations(Map<String, Object> raw, DefaultMissionBuilder builder) {
        if (raw.containsKey("recommendations")) {
            Object obj = raw.get("recommendations");
            if (obj instanceof List) {
                List<?> list = (List<?>) obj;
                for (Object item : list) {
                    if (item instanceof String) {
                        builder.addRecommendation((String) item);
                    }
                }
            }
        }
    }

    private static void extractArtifactsRecovered(Map<String, Object> raw, DefaultMissionBuilder builder) {
        if (raw.containsKey("artifactsRecovered")) {
            Object obj = raw.get("artifactsRecovered");
            if (obj instanceof List) {
                List<?> list = (List<?>) obj;
                for (Object item : list) {
                    if (item instanceof String) {
                        builder.addArtifactRecovered((String) item);
                    }
                }
            }
        }
    }

    private static void extractEvacuationZones(Map<String, Object> raw, DefaultMissionBuilder builder) {
        if (raw.containsKey("evacuationZones")) {
            Object obj = raw.get("evacuationZones");
            if (obj instanceof List) {
                List<?> list = (List<?>) obj;
                for (Object item : list) {
                    if (item instanceof String) {
                        builder.addEvacuationZone((String) item);
                    }
                }
            }
        }
    }

    private static void extractStatusEffects(Map<String, Object> raw, DefaultMissionBuilder builder) {
        if (raw.containsKey("statusEffects")) {
            Object obj = raw.get("statusEffects");
            if (obj instanceof List) {
                List<?> list = (List<?>) obj;
                for (Object item : list) {
                    if (item instanceof String) {
                        builder.addStatusEffect((String) item);
                    }
                }
            }
        }
    }

    @Override
    public MissionBuilder withMissionId(String id) { 
        this.missionId = id; 
        return this; 
    }
    
    @Override
    public MissionBuilder withDate(LocalDate date) { 
        this.date = date; 
        return this; 
    }
    
    @Override
    public MissionBuilder withLocation(String location) { 
        this.location = location; 
        return this; 
    }
    
    @Override
    public MissionBuilder withOutcome(String outcome) { 
        this.outcome = outcome; 
        return this; 
    }
    
    @Override
    public MissionBuilder withCurse(Curse curse) { 
        this.curse = curse; 
        return this; 
    }
    
    @Override
    public MissionBuilder withDamageCost(double cost) { 
        this.damageCost = cost; 
        return this; 
    }
    
    @Override
    public MissionBuilder withNote(String notes) { 
        this.notes = notes; 
        return this; 
    }
    
    @Override
    public MissionBuilder addSorcerer(Sorcerer s) { 
        if (s != null) sorcerers.add(s); 
        return this; 
    }
    
    @Override
    public MissionBuilder addTechnique(Technique t) { 
        if (t != null) techniques.add(t);
        return this; 
    }
    
    @Override
    public MissionBuilder addOperationTimeline(OperationTimeLine ot) { 
        if (ot != null) operationTimeLine.add(ot); 
        return this; 
    }
    
    @Override
    public MissionBuilder addOperationTag(String tag) { 
        if (tag != null) operationTags.add(tag); 
        return this; 
    }
    
    @Override
    public MissionBuilder addSupportUnit(String unit) { 
        if (unit != null) supportUnits.add(unit); 
        return this; 
    }
    
    @Override
    public MissionBuilder addRecommendation(String rec) { 
        if (rec != null) recommendations.add(rec); 
        return this; 
    }
    
    @Override
    public MissionBuilder addArtifactRecovered(String art) { 
        if (art != null) artifactsRecovered.add(art); 
        return this; 
    }
    
    @Override
    public MissionBuilder addEvacuationZone(String zone) { 
        if (zone != null) evacuationZones.add(zone); 
        return this; 
    }
    
    @Override
    public MissionBuilder addStatusEffect(String effect) { 
        if (effect != null) statusEffects.add(effect); 
        return this; 
    }
    
    @Override
    public MissionBuilder withEconomicAssessment(EconomicAssessment ea) { 
        this.economicAssessment = ea; 
        return this; 
    }
    
    @Override
    public MissionBuilder withCivilianImpact(CivilianImpact ci) { 
        this.civilianImpact = ci; 
        return this; 
    }
    
    @Override
    public MissionBuilder withEnemyActivity(EnemyActivity ea) { 
        this.enemyActivity = ea; 
        return this; 
    }
    
    @Override
    public MissionBuilder withEnvironmentConditions(EnvironmentConditions ec) { 
        this.environmentConditions = ec; 
        return this; 
    }

    @Override
    public Mission build() {
        Mission m = new Mission();
        m.setMissionId(missionId);
        m.setDate(date);
        m.setLocation(location);
        m.setOutcome(outcome);
        m.setCurse(curse);
        m.setDamageCost(damageCost);
        m.setNote(notes);
        sorcerers.forEach(m::addSorcerer);
        techniques.forEach(m::addTechnique);
        operationTimeLine.forEach(m::addOperationTimeline);
        operationTags.forEach(m::addOperationTag);
        supportUnits.forEach(m::addSupportUnit);
        recommendations.forEach(m::addRecommendation);
        artifactsRecovered.forEach(m::addArtifactRecovered);
        evacuationZones.forEach(m::addEvacuationZone);
        statusEffects.forEach(m::addStatusEffect);
        m.setEconomicAssessment(economicAssessment);
        m.setCivilianImpact(civilianImpact);
        m.setEnemyActivity(enemyActivity);
        m.setEnvironmentConditions(environmentConditions);
        return m;
    }
    
    @Override
    public MissionBuilder withSorcerers(List<Sorcerer> sorcerers) {
        this.sorcerers.clear();
        if (sorcerers != null) this.sorcerers.addAll(sorcerers);
        return this;
    }
    @Override
    public MissionBuilder withTechniques(List<Technique> techniques) {
        this.techniques.clear();
        if (techniques != null) this.techniques.addAll(techniques);
        return this;
    }

    @Override
    public MissionBuilder withOperationTimeline(List<OperationTimeLine> timeline) {
        this.operationTimeLine.clear();
        if (timeline != null) this.operationTimeLine.addAll(timeline);
        return this;
    }

    @Override
    public MissionBuilder withOperationTags(List<String> tags) {
        this.operationTags.clear();
        if (tags != null) this.operationTags.addAll(tags);
        return this;
    }
    
    @Override
    public MissionBuilder withSupportUnits(List<String> supportUnits) {
        this.supportUnits.clear();
        if (supportUnits != null) this.supportUnits.addAll(supportUnits);
        return this;
    }
    
    @Override
    public MissionBuilder withRecommendations(List<String> recommendations) {
        this.recommendations.clear();
        if (recommendations != null) this.recommendations.addAll(recommendations);
        return this;
    }

    @Override
    public MissionBuilder withArtifactsRecovered(List<String> artifacts) {
        this.artifactsRecovered.clear();
        if (artifacts != null) this.artifactsRecovered.addAll(artifacts);
        return this;
    }

    @Override
    public MissionBuilder withEvacuationZones(List<String> zones) {
        this.evacuationZones.clear();
        if (zones != null) this.evacuationZones.addAll(zones);
        return this;
    }

    @Override
    public MissionBuilder withStatusEffects(List<String> effects) {
        this.statusEffects.clear();
        if (effects != null) this.statusEffects.addAll(effects);
        return this;
    }
}
