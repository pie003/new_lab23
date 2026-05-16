/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dbManager;

import MissionBuilder.DefaultMissionBuilder;
import MissionBuilder.MissionFilter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import new_lab2.MissionObjects.CivilianImpact;
import new_lab2.MissionObjects.Curse;
import new_lab2.MissionObjects.EconomicAssessment;
import new_lab2.MissionObjects.EnemyActivity;
import new_lab2.MissionObjects.EnvironmentConditions;
import new_lab2.MissionObjects.Mission;
import new_lab2.MissionObjects.OperationTimeLine;
import new_lab2.MissionObjects.Sorcerer;
import new_lab2.MissionObjects.Technique;
import org.springframework.stereotype.Service;

/**
 *
 * @author Ирина
 */
@Service
public class dbManager {
    private final String URL = "jdbc:postgresql://192.168.0.178:5432/postgres";
    private final String USER = "add_user";
    private final String PASSWORD = "adduserpass";
    
    static {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("PostgreSQL Driver not found", e);
        }
    }

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
    
    public void saveMission(Mission mission) throws SQLException {
        String missionId = mission.getMissionId();
        if (missionId == null || missionId.trim().isEmpty()) {
            throw new IllegalArgumentException("missionId не может быть пустым");
        }

        String url = "jdbc:postgresql://192.168.0.178:5432/postgres";
        String user = "add_user";
        String password = "adduserpass";

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            conn.setAutoCommit(false);
            try {
                int newVersion = getNextVersion(conn, missionId);
                insertMission(conn, mission, newVersion);
                insertCurse(conn, mission, newVersion);
                insertSorcerers(conn, mission, newVersion);
                insertTechniques(conn, mission, newVersion);
                insertOperationTimeline(conn, mission, newVersion);
                insertEconomicAssessment(conn, mission, newVersion);
                insertCivilianImpact(conn, mission, newVersion);
                insertEnemyActivity(conn, mission, newVersion);
                insertEnvironmentConditions(conn, mission, newVersion);
                insertStringList(conn, "mission_arch.mission_operation_tag", mission, newVersion, mission.getOperationTags());
                insertStringList(conn, "mission_arch.mission_support_unit", mission, newVersion, mission.getSupportUnits());
                insertStringList(conn, "mission_arch.mission_recommendation", mission, newVersion, mission.getRecommendations());
                insertStringList(conn, "mission_arch.mission_artifact", mission, newVersion, mission.getArtifactsRecovered());
                insertStringList(conn, "mission_arch.mission_evacuation_zone", mission, newVersion, mission.getEvacuationZones());
                insertStringList(conn, "mission_arch.mission_status_effect", mission, newVersion, mission.getStatusEffects());
                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }
    
    private int getNextVersion(Connection conn, String missionId) throws SQLException {
        String sql = "SELECT COALESCE(MAX(version), 0) FROM mission_arch.mission WHERE mission_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, missionId);
            ResultSet rs = ps.executeQuery();
            rs.next();
            int maxVersion = rs.getInt(1);
            return maxVersion + 1;
        }
    }
    
    private void insertMission(Connection conn, Mission mission, int version) throws SQLException {
        String sql = "INSERT INTO mission_arch.mission (mission_id, version, date, location, outcome, damage_cost, notes) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, mission.getMissionId());
            ps.setInt(2, version);
            ps.setObject(3, mission.getDate());
            ps.setString(4, mission.getLocation());
            ps.setString(5, mission.getOutcome());
            ps.setDouble(6, mission.getDamageCost());
            ps.setString(7, mission.getNotes());
            ps.executeUpdate();
        }
    }
    
    private void insertCurse(Connection conn, Mission mission, int version) throws SQLException {
        if (mission.getCurse() == null) return;
        String sql = "INSERT INTO mission_arch.curse (mission_id, version, name, threat_level) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, mission.getMissionId());
            ps.setInt(2, version);
            ps.setString(3, mission.getCurse().getName());
            ps.setString(4, mission.getCurse().getThreatLevel());
            ps.executeUpdate();
        }
    }
    
    private void insertSorcerers(Connection conn, Mission mission, int version) throws SQLException {
        if (mission.getSorcerers() == null) return;
        String sql = "INSERT INTO mission_arch.sorcerer (mission_id, version, name, rank) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            for (Sorcerer s : mission.getSorcerers()) {
                ps.setString(1, mission.getMissionId());
                ps.setInt(2, version);
                ps.setString(3, s.getName());
                ps.setString(4, s.getRank());
                ps.addBatch();
            }
            ps.executeBatch();
        }
    }
    
    private void insertTechniques(Connection conn, Mission mission, int version) throws SQLException {
        if (mission.getTechniques() == null || mission.getTechniques().isEmpty()) return;
        String sql = "INSERT INTO mission_arch.technique (mission_id, version, name, type, owner, damage) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            for (Technique t : mission.getTechniques()) {
                ps.setString(1, mission.getMissionId());
                ps.setInt(2, version);
                ps.setString(3, t.getName());
                ps.setString(4, t.getType());
                ps.setString(5, t.getOwner());
                ps.setDouble(6, t.getDamage());
                ps.addBatch();
            }
            ps.executeBatch();
        }
    }
    
    private void insertOperationTimeline(Connection conn, Mission mission, int version) throws SQLException {
        if (mission.getOperationTimeline() == null || mission.getOperationTimeline().isEmpty()) return;
        String sql = "INSERT INTO mission_arch.operation_timeline (mission_id, version, timestamp, type, description) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            for (OperationTimeLine ot : mission.getOperationTimeline()) {
                ps.setString(1, mission.getMissionId());
                ps.setInt(2, version);
                ps.setObject(3, ot.getTimestamp());
                ps.setString(4, ot.getType());
                ps.setString(5, ot.getDescription());
                ps.addBatch();
            }
            ps.executeBatch();
        }
    }

    private void insertEconomicAssessment(Connection conn, Mission mission, int version) throws SQLException {
        if (mission.getEconomicAssessment() == null) return;
        String sql = "INSERT INTO mission_arch.economic_assessment (mission_id, version, total_damage_cost, infrastructure_damage, commercial_damage, transport_damage, recovery_estimate_days, insurance_covered) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, mission.getMissionId());
            ps.setInt(2, version);
            ps.setDouble(3, mission.getEconomicAssessment().getTotalDamageCost());
            ps.setDouble(4, mission.getEconomicAssessment().getInfrastructureDamage());
            ps.setDouble(5, mission.getEconomicAssessment().getCommercialDamage());
            ps.setDouble(6, mission.getEconomicAssessment().getTransportDamage());
            ps.setDouble(7, mission.getEconomicAssessment().getRecoveryEstimateDays());
            ps.setBoolean(8, mission.getEconomicAssessment().isInsuranceCovered());
            ps.executeUpdate();
        }
    }

    private void insertCivilianImpact(Connection conn, Mission mission, int version) throws SQLException {
        if (mission.getCivilianImpact() == null) return;
        String sql = "INSERT INTO mission_arch.civilian_impact (mission_id, version, evacuated, injured, missing, public_exposure_risk) " +
                     "VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, mission.getMissionId());
            ps.setInt(2, version);
            ps.setDouble(3, mission.getCivilianImpact().getEvacuated());
            ps.setDouble(4, mission.getCivilianImpact().getInjured());
            ps.setDouble(5, mission.getCivilianImpact().getMissing());
            ps.setString(6, mission.getCivilianImpact().getPublicExposureRisk());
            ps.executeUpdate();
        }
    }

    private void insertEnvironmentConditions(Connection conn, Mission mission, int version) throws SQLException {
        if (mission.getEnvironmentConditions() == null) return;
        String sql = "INSERT INTO mission_arch.environment_conditions (mission_id, version, weather, time_of_day, visibility, cursed_energy_density) " +
                     "VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, mission.getMissionId());
            ps.setInt(2, version);
            ps.setString(3, mission.getEnvironmentConditions().getWeather());
            ps.setString(4, mission.getEnvironmentConditions().getTimeOfDay());
            ps.setString(5, mission.getEnvironmentConditions().getVisibility());
            ps.setDouble(6, mission.getEnvironmentConditions().getCursedEnergyDensity());
            ps.executeUpdate();
        }
    }

    private void insertEnemyActivity(Connection conn, Mission mission, int version) throws SQLException {
        if (mission.getEnemyActivity() == null) return;   
        String sqlMain = "INSERT INTO mission_arch.enemy_activity (mission_id, version, behavior_type, mobility, escalation_risk) " +
                         "VALUES (?, ?, ?, ?, ?) RETURNING id";
        long enemyActivityId;
        try (PreparedStatement ps = conn.prepareStatement(sqlMain)) {
            ps.setString(1, mission.getMissionId());
            ps.setInt(2, version);
            ps.setString(3, mission.getEnemyActivity().getBehaviorType());
            ps.setString(4, mission.getEnemyActivity().getMobility());
            ps.setString(5, mission.getEnemyActivity().getEscalationRisk());
            ResultSet rs = ps.executeQuery();
            rs.next();
            enemyActivityId = rs.getLong(1);
        }

        insertEnemyStringList(conn, "mission_arch.enemy_target_priority", mission, version, enemyActivityId, mission.getEnemyActivity().getTargetPriority());
        insertEnemyStringList(conn, "mission_arch.enemy_attack_pattern", mission, version, enemyActivityId, mission.getEnemyActivity().getAttackPatterns());
        insertEnemyStringList(conn, "mission_arch.enemy_countermeasure", mission, version, enemyActivityId, mission.getEnemyActivity().getCountermeasuresUsed());
    }

    private void insertEnemyStringList(Connection conn, String table, Mission mission, int version, long enemyActivityId, List<String> list) throws SQLException {
        if (list == null || list.isEmpty()) return;
        String sql = "INSERT INTO " + table + " (mission_id, version, enemy_activity_id, value) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            for (String val : list) {
                ps.setString(1, mission.getMissionId());
                ps.setInt(2, version);
                ps.setLong(3, enemyActivityId);
                ps.setString(4, val);
                ps.addBatch();
            }
            ps.executeBatch();
        }
    }
    
    private void insertStringList(Connection conn, String tableName, Mission mission, int version, List<String> list) throws SQLException {
        if (list == null || list.isEmpty()) return;
        String sql = "INSERT INTO " + tableName + " (mission_id, version, value) VALUES (?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            for (String value : list) {
                ps.setString(1, mission.getMissionId());
                ps.setInt(2, version);
                ps.setString(3, value);
                ps.addBatch();
            }
            ps.executeBatch();
        }
    }

    public List<Mission> getAllMissions() throws SQLException {
        List<Mission> missions = new ArrayList<>();
        String sql = "SELECT DISTINCT mission_id FROM mission_arch.mission";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                String missionId = rs.getString("mission_id");
                Mission mission = loadMission(conn, missionId);
                if (mission != null) missions.add(mission);
            }
        }
        return missions;
    }
    
    private int getMaxVersion(Connection conn, String tableName, String missionId) throws SQLException {
        String sql = "SELECT COALESCE(MAX(version), 0) FROM " + tableName + " WHERE mission_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, missionId);
            ResultSet rs = ps.executeQuery();
            rs.next();
            return rs.getInt(1);
        }
    }
    
    private Curse loadCurse(Connection conn, String missionId) throws SQLException {
        int version = getMaxVersion(conn, "mission_arch.curse", missionId);
        if (version == 0) return null;
        String sql = "SELECT name, threat_level FROM mission_arch.curse WHERE mission_id = ? AND version = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, missionId);
            ps.setInt(2, version);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Curse curse = new Curse();
                curse.setName(rs.getString("name"));
                curse.setThreatLevel(rs.getString("threat_level"));
                return curse;
            }
            return null;
        }
    }
    
    private List<Sorcerer> loadSorcerers(Connection conn, String missionId) throws SQLException {
        int version = getMaxVersion(conn, "mission_arch.sorcerer", missionId);
        if (version == 0) return new ArrayList<>();
        List<Sorcerer> list = new ArrayList<>();
        String sql = "SELECT name, rank FROM mission_arch.sorcerer WHERE mission_id = ? AND version = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, missionId);
            ps.setInt(2, version);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Sorcerer s = new Sorcerer();
                s.setName(rs.getString("name"));
                s.setRank(rs.getString("rank"));
                list.add(s);
            }
        }
        return list;
    }
    
    private List<Technique> loadTechniques(Connection conn, String missionId) throws SQLException {
        int version = getMaxVersion(conn, "mission_arch.technique", missionId);
        if (version == 0) return new ArrayList<>();
        List<Technique> list = new ArrayList<>();
        String sql = "SELECT name, type, owner, damage FROM mission_arch.technique WHERE mission_id = ? AND version = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, missionId);
            ps.setInt(2, version);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Technique t = new Technique();
                t.setName(rs.getString("name"));
                t.setType(rs.getString("type"));
                t.setOwner(rs.getString("owner"));
                t.setDamage(rs.getDouble("damage"));
                list.add(t);
            }
        }
        return list;
    }
    
    private List<OperationTimeLine> loadOperationTimeline(Connection conn, String missionId) throws SQLException {
        int version = getMaxVersion(conn, "mission_arch.operation_timeline", missionId);
        if (version == 0) return new ArrayList<>();
        List<OperationTimeLine> list = new ArrayList<>();
        String sql = "SELECT timestamp, type, description FROM mission_arch.operation_timeline WHERE mission_id = ? AND version = ? ORDER BY timestamp";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, missionId);
            ps.setInt(2, version);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                OperationTimeLine ot = new OperationTimeLine();
                ot.setTimestamp(rs.getObject("timestamp", LocalDateTime.class));
                ot.setType(rs.getString("type"));
                ot.setDescription(rs.getString("description"));
                list.add(ot);
            }
        }
        return list;
    }
    
    private EconomicAssessment loadEconomicAssessment(Connection conn, String missionId) throws SQLException {
        int version = getMaxVersion(conn, "mission_arch.economic_assessment", missionId);
        if (version == 0) return null;
        String sql = "SELECT total_damage_cost, infrastructure_damage, commercial_damage, transport_damage, recovery_estimate_days, insurance_covered " +
                     "FROM mission_arch.economic_assessment WHERE mission_id = ? AND version = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, missionId);
            ps.setInt(2, version);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                EconomicAssessment ea = new EconomicAssessment();
                ea.setTotalDamageCost(rs.getDouble("total_damage_cost"));
                ea.setInfrastructureDamage(rs.getDouble("infrastructure_damage"));
                ea.setCommercialDamage(rs.getDouble("commercial_damage"));
                ea.setTransportDamage(rs.getDouble("transport_damage"));
                ea.setRecoveryEstimateDays(rs.getDouble("recovery_estimate_days"));
                ea.setInsuranceCovered(rs.getBoolean("insurance_covered"));
                return ea;
            }
            return null;
        }
    }
    
    private CivilianImpact loadCivilianImpact(Connection conn, String missionId) throws SQLException {
        int version = getMaxVersion(conn, "mission_arch.civilian_impact", missionId);
        if (version == 0) return null;
        String sql = "SELECT evacuated, injured, missing, public_exposure_risk FROM mission_arch.civilian_impact WHERE mission_id = ? AND version = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, missionId);
            ps.setInt(2, version);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                CivilianImpact ci = new CivilianImpact();
                ci.setEvacuated(rs.getDouble("evacuated"));
                ci.setInjured(rs.getDouble("injured"));
                ci.setMissing(rs.getDouble("missing"));
                ci.setPublicExposureRisk(rs.getString("public_exposure_risk"));
                return ci;
            }
            return null;
        }
    }
    
    private EnvironmentConditions loadEnvironmentConditions(Connection conn, String missionId) throws SQLException {
        int version = getMaxVersion(conn, "mission_arch.environment_conditions", missionId);
        if (version == 0) return null;
        String sql = "SELECT weather, time_of_day, visibility, cursed_energy_density FROM mission_arch.environment_conditions WHERE mission_id = ? AND version = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, missionId);
            ps.setInt(2, version);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                EnvironmentConditions ec = new EnvironmentConditions();
                ec.setWeather(rs.getString("weather"));
                ec.setTimeOfDay(rs.getString("time_of_day"));
                ec.setVisibility(rs.getString("visibility"));
                ec.setCursedEnergyDensity(rs.getDouble("cursed_energy_density"));
                return ec;
            }
            return null;
        }
    }
    
    private EnemyActivity loadEnemyActivity(Connection conn, String missionId) throws SQLException {
        int version = getMaxVersion(conn, "mission_arch.enemy_activity", missionId);
        if (version == 0) return null;
        String sql = "SELECT id, behavior_type, mobility, escalation_risk FROM mission_arch.enemy_activity WHERE mission_id = ? AND version = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, missionId);
            ps.setInt(2, version);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                EnemyActivity ea = new EnemyActivity();
                ea.setBehaviorType(rs.getString("behavior_type"));
                ea.setMobility(rs.getString("mobility"));
                ea.setEscalationRisk(rs.getString("escalation_risk"));
                long enemyActivityId = rs.getLong("id");
                ea.setTargetPriority(loadSimpleStringList(conn, "mission_arch.enemy_target_priority", "enemy_activity_id", enemyActivityId));
                ea.setAttackPatterns(loadSimpleStringList(conn, "mission_arch.enemy_attack_pattern", "enemy_activity_id", enemyActivityId));
                ea.setCountermeasuresUsed(loadSimpleStringList(conn, "mission_arch.enemy_countermeasure", "enemy_activity_id", enemyActivityId));
                return ea;
            }
            return null;
        }
    }
    
    private List<String> loadSimpleStringList(Connection conn, String tableName, String fkColumn, long fkValue) throws SQLException {
        List<String> list = new ArrayList<>();
        String sql = "SELECT value FROM " + tableName + " WHERE " + fkColumn + " = ? ORDER BY id";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, fkValue);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(rs.getString("value"));
            }
        }
        return list;
    }
    
    private List<String> loadStringList(Connection conn, String tableName, String missionId) throws SQLException {
        int version = getMaxVersion(conn, tableName, missionId);
        if (version == 0) return new ArrayList<>();
        List<String> list = new ArrayList<>();
        String sql = "SELECT value FROM " + tableName + " WHERE mission_id = ? AND version = ? ORDER BY id";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, missionId);
            ps.setInt(2, version);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(rs.getString("value"));
            }
        }
        return list;
    }
    
    private Mission loadMission(Connection conn,String missionId) throws SQLException {
        int version = getMaxVersion(conn, "mission_arch.mission", missionId);
        if (version == 0) return null;

        String sql = "SELECT date, location, outcome, damage_cost, notes FROM mission_arch.mission WHERE mission_id = ? AND version = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, missionId);
            ps.setInt(2, version);
            ResultSet rs = ps.executeQuery();
            if (!rs.next()) return null;

            Curse curse = loadCurse(conn, missionId);
            List<Sorcerer> sorcerers = loadSorcerers(conn, missionId);
            List<Technique> techniques = loadTechniques(conn, missionId);
            List<OperationTimeLine> timeline = loadOperationTimeline(conn, missionId);
            EconomicAssessment economicAssessment = loadEconomicAssessment(conn, missionId);
            CivilianImpact civilianImpact = loadCivilianImpact(conn, missionId);
            EnemyActivity enemyActivity = loadEnemyActivity(conn, missionId);
            EnvironmentConditions environmentConditions = loadEnvironmentConditions(conn, missionId);
            List<String> operationTags = loadStringList(conn, "mission_arch.mission_operation_tag", missionId);
            List<String> supportUnits = loadStringList(conn, "mission_arch.mission_support_unit", missionId);
            List<String> recommendations = loadStringList(conn, "mission_arch.mission_recommendation", missionId);
            List<String> artifacts = loadStringList(conn, "mission_arch.mission_artifact", missionId);
            List<String> evacuationZones = loadStringList(conn, "mission_arch.mission_evacuation_zone", missionId);
            List<String> statusEffects = loadStringList(conn, "mission_arch.mission_status_effect", missionId);

            Mission mission = new DefaultMissionBuilder()
                .withMissionId(missionId)
                .withDate(rs.getObject("date", LocalDate.class))
                .withLocation(rs.getString("location"))
                .withOutcome(rs.getString("outcome"))
                .withDamageCost(rs.getDouble("damage_cost"))
                .withNote(rs.getString("notes"))
                .withCurse(curse)
                .withSorcerers(sorcerers)
                .withTechniques(techniques)
                .withOperationTimeline(timeline)
                .withEconomicAssessment(economicAssessment)
                .withCivilianImpact(civilianImpact)
                .withEnemyActivity(enemyActivity)
                .withEnvironmentConditions(environmentConditions)
                .withOperationTags(operationTags)
                .withSupportUnits(supportUnits)
                .withRecommendations(recommendations)
                .withArtifactsRecovered(artifacts)
                .withEvacuationZones(evacuationZones)
                .withStatusEffects(statusEffects)
                .build();
            return mission;            
        }
    } 
    
    public Mission loadLatestMission(String missionId) throws SQLException {
        try (Connection conn = getConnection()) {
            return loadMission(conn, missionId);
        }
    }
    
    public List<Mission> filterMissions(MissionFilter filter) throws SQLException {
        List<Mission> all = getAllMissions();
        return all.stream()
            .filter(m -> meetsFilter(m, filter))
            .collect(Collectors.toList());
    }

    private boolean meetsFilter(Mission m, MissionFilter f) {
        if (f.getStartDate() != null && m.getDate().isBefore(f.getStartDate())) return false;
        if (f.getEndDate() != null && m.getDate().isAfter(f.getEndDate())) return false;
        if (f.getLocation() != null && !m.getLocation().toLowerCase().contains(f.getLocation().toLowerCase())) return false;
        if (f.getOutcome() != null && !f.getOutcome().equals(m.getOutcome())) return false;
        if (f.getThreatLevel() != null && (m.getCurse() == null || !f.getThreatLevel().equals(m.getCurse().getThreatLevel()))) return false;
        return true;
    }
}
