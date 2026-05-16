/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package new_lab2.Handlers;

import MissionBuilder.DefaultMissionBuilder;
import new_lab2.MissionObjects.Mission;
import java.io.FileReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 *
 * @author Ирина
 */
public class JsonFileHandler extends BaseFileHandler{
    @Override
    public Mission handleFile(String filePath) throws Exception {
        if (filePath.endsWith(".json")) {
            try (Reader reader = new FileReader(filePath)) {
                StringBuilder content = new StringBuilder();
                int c;
                while ((c = reader.read()) != -1) {
                    content.append((char) c);
                }
                JSONObject jsonObject = new JSONObject(content.toString());
                Map<String, Object> rawMap = jsonToMap(jsonObject);
                Mission mission = DefaultMissionBuilder.buildFromMap(rawMap);
                return mission;
            }
        } else if (nextHandler != null) {
            return nextHandler.handleFile(filePath);
        } else {
            throw new UnsupportedOperationException("Unsupported file format");
        }
    }
    
    private Map<String, Object> jsonToMap(JSONObject json) {
        Map<String, Object> map = new LinkedHashMap<>();
        for (String key : json.keySet()) {
            Object value = json.get(key);
            map.put(key, convertJsonValue(value));
        }
        return map;
    }
    
    private Object convertJsonValue(Object value) {
        if (value == null || value == JSONObject.NULL) {
            return null;
        }
        if (value instanceof JSONObject) {
            return jsonToMap((JSONObject) value);
        }
        if (value instanceof JSONArray) {
            JSONArray array = (JSONArray) value;
            List<Object> list = new ArrayList<>();
            for (int i = 0; i < array.length(); i++) {
                list.add(convertJsonValue(array.get(i)));
            }
            return list;
        }
        return value;
    }
}
