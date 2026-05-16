/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package new_lab2.Handlers;

import MissionBuilder.DefaultMissionBuilder;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;
import new_lab2.MissionObjects.Mission;
import org.yaml.snakeyaml.Yaml;

/**
 *
 * @author Ирина
 */
public class YamlFileHandler extends BaseFileHandler{
    @Override
    public Mission handleFile(String filePath) throws Exception {
        if (filePath.endsWith(".yaml") || filePath.endsWith(".yml")) {
            Map<String, Object> rawMap = parseYamlToMap(filePath);
            Mission mission = DefaultMissionBuilder.buildFromMap(rawMap);
            return mission;
        } else if (nextHandler != null) {
            return nextHandler.handleFile(filePath);
        } else {
            throw new UnsupportedOperationException("Unsupported file format: " + filePath);
        }
    }

    private Map<String, Object> parseYamlToMap(String filePath) throws Exception {
        try (InputStream input = new FileInputStream(filePath)) {
            Yaml yaml = new Yaml();
            Object obj = yaml.load(input);
            if (obj instanceof Map) {
                return (Map<String, Object>) obj;
            } else {
                Map<String, Object> wrapper = new LinkedHashMap<>();
                wrapper.put("value", obj);
                return wrapper;
            }
        }
    }
}
