/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package App;

import MissionBuilder.MissionFilter;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import new_lab2.MissionObjects.Mission;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

/**
 *
 * @author Ирина
 */
@RestController
@RequestMapping("/api/missions")
public class MissionController {

    @Autowired
    private MissionService missionService;

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> uploadMission(@RequestParam("file") MultipartFile file) {
        try {
            String missionId = missionService.uploadMission(file);
            return ResponseEntity.ok(Map.of("missionId", missionId));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        } catch (SQLException e) {
            return ResponseEntity.internalServerError().body(Map.of("error", "Ошибка базы данных: " + e.getMessage()));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body(Map.of("error", "Внутренняя ошибка сервера: " + e.getMessage()));        
        }
    }

    @GetMapping
    public List<Mission> listMissions() throws Exception {
        return missionService.getAllMissions();
    }

    @PostMapping("/filter")
    public ResponseEntity<?> filterMissions(@RequestBody MissionFilter filter) {
        try {
            List<Mission> missions = missionService.filterMissions(filter);
            return ResponseEntity.ok(missions);
        } catch (SQLException e) {
            return ResponseEntity.internalServerError().body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/{missionId}/report")
    public String getReport(@PathVariable String missionId) throws Exception {
        return missionService.generateReport(missionId);
    }
    
}
