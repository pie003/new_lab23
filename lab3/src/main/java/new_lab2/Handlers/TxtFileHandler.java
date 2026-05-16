/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package new_lab2.Handlers;

import MissionBuilder.DefaultMissionBuilder;
import new_lab2.MissionObjects.Mission;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author Ирина
 */
public class TxtFileHandler extends BaseFileHandler{
    @Override
    public Mission handleFile(String filePath) throws Exception {
        if (filePath.endsWith(".txt")) {
            Map<String, Object> rawMap = txtToMap(filePath);
            Mission mission = DefaultMissionBuilder.buildFromMap(rawMap);

            return mission;
        }
        else if (nextHandler != null) {
            return nextHandler.handleFile(filePath);
        } else {
            throw new UnsupportedOperationException("Unsupported file format");
        }
    }    
        
    private Map<String, Object> txtToMap(String filePath) throws Exception {
        Map<String, Object> root = new LinkedHashMap<>();
        Map<String, List<Map<String, Object>>> listBuckets = new HashMap<>();
        Map<String, List<String>> stringListBuckets = new HashMap<>();

        Map<String, Object> currentSection = null;
        String currentSectionName = null;
        boolean isPlainStringList = false;

        Map<String, String> renameMap = new HashMap<>();
        renameMap.put("environment", "environmentConditions");
        renameMap.put("sorcerer", "sorcerers");
        renameMap.put("technique", "techniques");
        renameMap.put("economic_assessment", "economicAssessment");
        renameMap.put("civilian_impact", "civilianImpact");
        renameMap.put("enemy_activity", "enemyActivity");
        renameMap.put("environment_conditions", "environmentConditions");
        renameMap.put("timeline_event", "operationTimeLine");
        renameMap.put("operation_tag", "operationTags");
        renameMap.put("support_unit", "supportUnits");
        renameMap.put("recommendation", "recommendations");
        renameMap.put("artifact_recovered", "artifactsRecovered");
        renameMap.put("evacuation_zone", "evacuationZones");
        renameMap.put("status_effect", "statusEffects");

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;

                if (line.startsWith("[") && line.endsWith("]")) {
                    if (currentSection != null && currentSectionName != null) {
                        saveSection(currentSectionName, currentSection, root, listBuckets, stringListBuckets, isPlainStringList, renameMap);
                    }
                    currentSectionName = line.substring(1, line.length() - 1);
                    currentSection = new LinkedHashMap<>();
                    isPlainStringList = false;
                    continue;
                }

                if (currentSection != null) {
                    if (line.contains("=")) {
                        String[] parts = line.split("=", 2);
                        currentSection.put(parts[0].trim(), parts[1].trim());
                    } else {
                        List<String> list = (List<String>) currentSection.computeIfAbsent("_values", k -> new ArrayList<>());
                        list.add(line);
                        isPlainStringList = true;
                    }
                }
            }
            if (currentSection != null && currentSectionName != null) {
                saveSection(currentSectionName, currentSection, root, listBuckets, stringListBuckets, isPlainStringList, renameMap);
            }
        }

        for (Map.Entry<String, List<Map<String, Object>>> entry : listBuckets.entrySet()) {
            root.put(entry.getKey(), entry.getValue());
        }
        // Добавляем собранные строковые списки
        for (Map.Entry<String, List<String>> entry : stringListBuckets.entrySet()) {
            root.put(entry.getKey(), entry.getValue());
        }

        return root;
    }

    private void saveSection(String sectionName, Map<String, Object> section,
                             Map<String, Object> root,
                             Map<String, List<Map<String, Object>>> listBuckets,
                             Map<String, List<String>> stringListBuckets,
                             boolean isPlainStringList,
                             Map<String, String> renameMap) {
        String key = sectionName.toLowerCase();
        if (renameMap.containsKey(key)) {
            key = renameMap.get(key);
        }

        if ("mission".equals(key)) {
            root.putAll(section);
            return;
        }

       if (isPlainStringList && section.containsKey("_values")) {
            List<String> values = (List<String>) section.get("_values");
            if (values != null && !values.isEmpty()) {
                if ("note".equals(key)) {
                    root.put(key, values.get(0));
                    return;
                }
                if (stringListBuckets.containsKey(key)) {
                    stringListBuckets.get(key).addAll(values);
                } else if (root.containsKey(key) && root.get(key) instanceof List) {
                    List<String> existing = (List<String>) root.remove(key);
                    List<String> combined = new ArrayList<>(existing);
                    combined.addAll(values);
                    stringListBuckets.put(key, combined);
                } else {
                    stringListBuckets.put(key, new ArrayList<>(values));
                }
            }
            return;
        }

        if (section.isEmpty()) {
            return;
        }

        for (Map.Entry<String, Object> entry : section.entrySet()) {
            Object val = entry.getValue();
            if (val instanceof String) {
                String str = (String) val;
                if (str.contains(",")) {
                    String[] parts = str.split("\\s*,\\s*");
                    if (parts.length > 1) {
                        section.put(entry.getKey(), Arrays.asList(parts));
                    }
                }
            }
        }

        if (root.containsKey(key)) {
            List<Map<String, Object>> bucket = listBuckets.computeIfAbsent(key, k -> new ArrayList<>());
            if (bucket.isEmpty()) {
                Object existing = root.remove(key);
                if (existing instanceof Map) {
                    bucket.add((Map<String, Object>) existing);
                }
            }
            bucket.add(section);
        } else {
            root.put(key, section);
        }
    }
}
