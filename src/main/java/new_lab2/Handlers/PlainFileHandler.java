/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package new_lab2.Handlers;

import MissionBuilder.DefaultMissionBuilder;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import new_lab2.MissionObjects.Mission;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 *
 * @author Ирина
 */
public class PlainFileHandler extends BaseFileHandler{
    
    private final JSONArray recordTypes;

    public PlainFileHandler() throws Exception {
        try (InputStream is = getClass().getResourceAsStream("/PlainFileConfig.json")) {
            if (is == null) throw new RuntimeException("Config file not found: /PlainFileConfig.json");
            String jsonText = new String(is.readAllBytes(), StandardCharsets.UTF_8);
            JSONObject config = new JSONObject(jsonText);
            this.recordTypes = config.getJSONArray("recordTypes");
        }
    }

   @Override
    public Mission handleFile(String filePath) throws Exception {
        String fileName = new File(filePath).getName();
        int lastDot = fileName.lastIndexOf('.');
        boolean hasExtension = lastDot > 0 && lastDot < fileName.length() - 1;

        if (hasExtension) {
            if (nextHandler != null) 
                return nextHandler.handleFile(filePath);
            else throw new UnsupportedOperationException("PlainFileHandler does not support files with extension: " + filePath);
        }

        Map<String, Object> root = new LinkedHashMap<>();
        Map<String, List<Object>> listBuckets = new HashMap<>();

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(filePath)))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                String[] parts = line.split("\\|");
                if (parts.length == 0) continue;
                String type = parts[0];

                JSONObject rule = findRuleForType(type);
                if (rule == null) continue;

                String target = rule.optString("target");
                switch (target) {
                    case "root": {
                        JSONArray fields = rule.getJSONArray("fields");
                        for (int i = 0; i < fields.length(); i++) {
                            JSONObject field = fields.getJSONObject(i);
                            int idx = field.getInt("index");
                            if (idx < parts.length) {
                                String targetKey = field.getString("targetKey");
                                Object value = extractValue(parts[idx], field);
                                root.put(targetKey, value);
                            }
                        }
                        break;
                    }
                    case "object": {
                        String objectKey = rule.getString("objectKey");
                        JSONArray objFields = rule.getJSONArray("fields");
                        Map<String, Object> obj = new LinkedHashMap<>();
                        for (int i = 0; i < objFields.length(); i++) {
                            JSONObject field = objFields.getJSONObject(i);
                            int idx = field.getInt("index");
                            if (idx < parts.length) {
                                String targetKey = field.getString("targetKey");
                                Object value = extractValue(parts[idx], field);
                                obj.put(targetKey, value);
                            }
                        }
                        putToRoot(root, objectKey, obj);
                        break;
                    }
                    case "list": {                        
                        String listKey = rule.getString("listKey");
                        JSONArray listFields = rule.getJSONArray("fields");
                        boolean isDirect = rule.optBoolean("isDirectValue", false);
                        Map<String, Object> listItem = new LinkedHashMap<>();
                        for (int i = 0; i < listFields.length(); i++) {
                            JSONObject field = listFields.getJSONObject(i);
                            int idx = field.getInt("index");
                            if (idx < parts.length) {
                                String targetKey = field.getString("targetKey");
                                Object value = extractValue(parts[idx], field);
                                if (field.optBoolean("isDirectValue", false)) {
                                    List<Object> bucket = listBuckets.computeIfAbsent(listKey, k -> new ArrayList<>());
                                    bucket.add(value);
                                } else {
                                    listItem.put(targetKey, value);
                                }
                            }
                        }
                        if (!isDirect && !listItem.isEmpty()) {
                            List<Object> bucket = listBuckets.computeIfAbsent(listKey, k -> new ArrayList<>());
                            bucket.add(listItem);
                        }
                        break;
                    }
                    case "multi-list": {
                        JSONArray mappings = rule.getJSONArray("mappings");
                        for (int i = 0; i < mappings.length(); i++) {
                            JSONObject mapping = mappings.getJSONObject(i);
                            int idx = mapping.getInt("index");
                            if (idx < parts.length) {
                                String targetListKey = mapping.getString("listKey");
                                Object val = extractValue(parts[idx], mapping);
                                List<Object> bucket = listBuckets.computeIfAbsent(targetListKey, k -> new ArrayList<>());
                                bucket.add(val);
                            }
                        }
                        break;
                    }
                    case "keyValuePairs": {
                        String kvObjectKey = rule.getString("objectKey");
                        Map<String, Object> kvMap = new LinkedHashMap<>();
                        for (int i = 1; i < parts.length; i++) {
                            String[] kv = parts[i].split("=", 2);
                            if (kv.length == 2) {
                                String k = kv[0];
                                String v = kv[1];
                                if (v.matches("-?\\d+(\\.\\d+)?")) {
                                    if (v.contains(".")) kvMap.put(k, Double.parseDouble(v));
                                    else kvMap.put(k, Integer.parseInt(v));
                                } else if (v.equalsIgnoreCase("true") || v.equalsIgnoreCase("false")) {
                                    kvMap.put(k, Boolean.parseBoolean(v));
                                } else {
                                    kvMap.put(k, v);
                                }
                            }
                        }
                        putToRoot(root, kvObjectKey, kvMap);
                        break;
                    }
                }
            }
        }

        for (Map.Entry<String, List<Object>> entry : listBuckets.entrySet()) {
            putToRoot(root, entry.getKey(), entry.getValue());
        }
        return DefaultMissionBuilder.buildFromMap(root);
    }

    private JSONObject findRuleForType(String type) {
        for (int i = 0; i < recordTypes.length(); i++) {
            JSONObject rule = recordTypes.getJSONObject(i);
            if (type.equals(rule.optString("type"))) return rule;
        }
        return null;
    }

    private Object extractValue(String raw, JSONObject fieldDef) {
        String value = raw;
        if (fieldDef.has("valuePrefix")) {
            String prefix = fieldDef.getString("valuePrefix");
            if (value.startsWith(prefix)) {
                value = value.substring(prefix.length());
            }
        }
        if (fieldDef.has("type")) {
            String type = fieldDef.getString("type");
            try {
                if ("double".equals(type)) {
                    return Double.parseDouble(value);
                } else if ("int".equals(type)) {
                    return Integer.parseInt(value);
                }
            } catch (NumberFormatException e) {
                return 0;
            }
        }
        return value;
    }

    private void putToRoot(Map<String, Object> root, String key, Object value) {
        if (key.contains(".")) {
            String[] parts = key.split("\\.");
            Map<String, Object> current = root;
            for (int i = 0; i < parts.length - 1; i++) {
                current = (Map<String, Object>) current.computeIfAbsent(parts[i], k -> new LinkedHashMap<>());
            }
            current.put(parts[parts.length - 1], value);
        } else {
            root.put(key, value);
        }
    }
}
