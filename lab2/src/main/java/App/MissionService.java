/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package App;

import MissionBuilder.MissionFilter;
import new_lab2.Handlers.*;
import new_lab2.MissionObjects.Mission;
import dbManager.dbManager;
import MissionReport.FullMissionReport;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author Ирина
 */

@Service
public class MissionService {

    private final dbManager dbManager = new dbManager();

    private BaseFileHandler createHandlerChain() throws Exception {
        return (BaseFileHandler) new JsonFileHandler()
                .setNext(new XmlFileHandler()
                .setNext(new TxtFileHandler()
                .setNext(new YamlFileHandler()
                .setNext(new PlainFileHandler()))));
    }

    public String uploadMission(MultipartFile file) throws Exception {
        Path tempFile = Files.createTempFile("mission_", file.getOriginalFilename());
        file.transferTo(tempFile.toFile());
        try {
            BaseFileHandler handler = createHandlerChain();
            Mission mission = handler.handleFile(tempFile.toString());
            if (mission == null || mission.getMissionId() == null) {
                throw new IllegalArgumentException("Не удалось распарсить миссию");
            }
            dbManager.saveMission(mission);
            return mission.getMissionId();
        } finally {
            Files.deleteIfExists(tempFile);
        }
    }

    public List<Mission> getAllMissions() throws SQLException {
        return dbManager.getAllMissions(); 
    }

    public Mission getLatestMission(String missionId) throws SQLException {
        return dbManager.loadLatestMission(missionId);
    }

    public String generateReport(String missionId) throws SQLException {
        Mission mission = getLatestMission(missionId);
        if (mission == null) return "Миссия не найдена";
        FullMissionReport reportGenerator = new FullMissionReport();
        return reportGenerator.generate(mission);
    }
    
    public List<Mission> filterMissions(MissionFilter filter) throws SQLException {
        return dbManager.filterMissions(filter);
    }
    
    
}
