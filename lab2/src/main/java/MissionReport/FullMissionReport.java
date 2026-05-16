/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MissionReport;

import java.util.List;
import new_lab2.MissionObjects.Curse;
import new_lab2.MissionObjects.Mission;
import new_lab2.MissionObjects.OperationTimeLine;
import new_lab2.MissionObjects.Sorcerer;
import new_lab2.MissionObjects.Technique;

/**
 *
 * @author Ирина
 */
public class FullMissionReport implements MissionReport {

    @Override
    public String generate(Mission mission) {
        if (mission == null) {
            return "Нет данных о миссии.";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("=== ПОЛНЫЙ ОТЧЕТ ПО МИССИИ ===\n\n");

        sb.append("ОСНОВНАЯ ИНФОРМАЦИЯ\n");
        sb.append("  ID: ").append(mission.getMissionId()).append("\n");
        sb.append("  Дата: ").append(mission.getDate()).append("\n");
        sb.append("  Локация: ").append(mission.getLocation()).append("\n");
        sb.append("  Итог: ").append(mission.getOutcome()).append("\n");

        if (mission.getDamageCost() > 0) {
            sb.append("  Ущерб: ").append(String.format("%.2f", mission.getDamageCost())).append(" йен\n");
        }
        sb.append("\n");

        Curse curse = mission.getCurse();
        sb.append("ПРОКЛЯТИЕ\n");
        sb.append("  Имя: ").append(curse.getName()).append("\n");
        sb.append("  Уровень угрозы: ").append(curse.getThreatLevel()).append("\n");
        sb.append("\n");

        if (mission.getSorcerers() != null && !mission.getSorcerers().isEmpty()) {
            sb.append("КОЛДУНЫ\n");
            for (Sorcerer s : mission.getSorcerers()) {
                sb.append("  - ").append(s.getName() != null ? s.getName() : "Без имени");
                if (s.getRank() != null && !s.getRank().isEmpty())
                    sb.append(" (").append(s.getRank()).append(")");
                sb.append("\n");
            }
            sb.append("\n");
        }

        if (mission.getTechniques() != null && !mission.getTechniques().isEmpty()) {
            sb.append("ПРИМЕНЕННЫЕ ТЕХНИКИ\n");
            for (Technique t : mission.getTechniques()) {
                sb.append("  - ").append(t.getName());
                sb.append(" (").append(t.getType()).append(")");
                sb.append("\n");
                sb.append("      Владелец: ").append(t.getOwner() != null ? t.getOwner() : "Неизвестно").append("\n");
                if (t.getDamage()!= 0){
                    sb.append("      Урон: ").append(String.format("%.2f", t.getDamage())).append("\n");
                } else {                             
                }
            }
            sb.append("\n");
        }

        if (mission.getEconomicAssessment() != null) {
            sb.append("ЭКОНОМИЧЕСКАЯ ОЦЕНКА\n");
            if (mission.getEconomicAssessment().getTotalDamageCost() != 0)
                sb.append("  Общий ущерб: ").append(mission.getEconomicAssessment().getTotalDamageCost()).append("\n");
            if (mission.getEconomicAssessment().getInfrastructureDamage() != 0)
                sb.append("  Ущерб инфраструктуре: ").append(mission.getEconomicAssessment().getInfrastructureDamage()).append("\n");
            if (mission.getEconomicAssessment().getCommercialDamage() != 0)
                sb.append("  Коммерческий ущерб: ").append(mission.getEconomicAssessment().getCommercialDamage()).append("\n");
            if (mission.getEconomicAssessment().getTransportDamage() != 0)
                sb.append("  Ущерб транспорту: ").append(mission.getEconomicAssessment().getTransportDamage()).append("\n");
            if (mission.getEconomicAssessment().getRecoveryEstimateDays() != 0)
                sb.append("  Оценка восстановления (дни): ").append(mission.getEconomicAssessment().getRecoveryEstimateDays()).append("\n");
            sb.append("  Страховое покрытие: ").append(mission.getEconomicAssessment().isInsuranceCovered()).append("\n");
            sb.append("\n");
        }

        if (mission.getCivilianImpact() != null) {
            sb.append("ВОЗДЕЙСТВИЕ НА ГРАЖДАНСКИХ\n");
            if (mission.getCivilianImpact().getEvacuated() > 0) {
                sb.append("  Эвакуировано: ").append(mission.getCivilianImpact().getEvacuated()).append("\n");
            }
            if (mission.getCivilianImpact().getInjured() > 0) {
                sb.append("  Раненые: ").append(mission.getCivilianImpact().getInjured()).append("\n");
            }
            if (mission.getCivilianImpact().getMissing() > 0) {
                sb.append("  Пропавшие без вести: ").append(mission.getCivilianImpact().getMissing()).append("\n");
            }
            if (mission.getCivilianImpact().getPublicExposureRisk()!= null && !mission.getCivilianImpact().getPublicExposureRisk().trim().isEmpty()) {
                sb.append("  Риск публичного воздействия: ").append(mission.getCivilianImpact().getPublicExposureRisk()).append("\n");
            }
            sb.append("\n");
        }

        if (mission.getEnemyActivity() != null) {
            sb.append("АКТИВНОСТЬ ВРАГА\n");
            if (mission.getEnemyActivity().getBehaviorType() != null && !mission.getEnemyActivity().getBehaviorType().isEmpty()) {
                sb.append("  Тип поведения: ").append(mission.getEnemyActivity().getBehaviorType()).append("\n");
            }
            if (mission.getEnemyActivity().getMobility() != null && !mission.getEnemyActivity().getMobility().isEmpty()) {
                sb.append("  Мобильность: ").append(mission.getEnemyActivity().getMobility()).append("\n");
            }
            if (mission.getEnemyActivity().getEscalationRisk() != null && !mission.getEnemyActivity().getEscalationRisk().isEmpty()) {
                sb.append("  Риск эскалации: ").append(mission.getEnemyActivity().getEscalationRisk()).append("\n");
            }
            List<String> targets = mission.getEnemyActivity().getTargetPriority();
            if (targets != null && !targets.isEmpty()) {
                sb.append("  Приоритеты целей: ").append(String.join(", ", targets)).append("\n");
            }
            List<String> patterns = mission.getEnemyActivity().getAttackPatterns();
            if (patterns != null && !patterns.isEmpty()) {
                sb.append("  Шаблоны атак: ").append(String.join(", ", patterns)).append("\n");
            }            
            if (mission.getEnemyActivity().getCountermeasuresUsed() != null && !mission.getEnemyActivity().getCountermeasuresUsed().isEmpty()) {
                sb.append("  Использованные контрмеры: ").append(String.join(", ", mission.getEnemyActivity().getCountermeasuresUsed())).append("\n");
            }
            sb.append("\n");
        }

        if (mission.getEnvironmentConditions() != null) {
            sb.append("УСЛОВИЯ ОКРУЖАЮЩЕЙ СРЕДЫ\n");
            if (mission.getEnvironmentConditions().getWeather() != null && !mission.getEnvironmentConditions().getWeather().isEmpty()) {
                sb.append("  Погода: ").append(mission.getEnvironmentConditions().getWeather()).append("\n");
            }
            if (mission.getEnvironmentConditions().getTimeOfDay() != null && !mission.getEnvironmentConditions().getTimeOfDay().isEmpty()) {
                sb.append("  Время суток: ").append(mission.getEnvironmentConditions().getTimeOfDay()).append("\n");
            }
            if (mission.getEnvironmentConditions().getVisibility() != null && !mission.getEnvironmentConditions().getVisibility().isEmpty()) {
                sb.append("  Видимость: ").append(mission.getEnvironmentConditions().getVisibility()).append("\n");
            }
            if (mission.getEnvironmentConditions().getCursedEnergyDensity() != 0) {
                sb.append("  Плотность проклятой энергии: ").append(mission.getEnvironmentConditions().getCursedEnergyDensity()).append("\n");
            }
            sb.append("\n");            
        }

        List<OperationTimeLine> timeline = mission.getOperationTimeline();
        if (timeline != null && !timeline.isEmpty()) {
            sb.append("ХРОНОЛОГИЯ СОБЫТИЙ\n");
            for (OperationTimeLine ot : timeline) {
                sb.append("  ").append(ot.getTimestamp()).append(": ");
                sb.append("[").append(ot.getType()).append("] ");
                sb.append(ot.getDescription()).append("\n");
            }
            sb.append("\n");
        }

        printStringListIfNotEmpty(sb, "ТЕГИ ОПЕРАЦИИ", mission.getOperationTags());
        printStringListIfNotEmpty(sb, "ПОДДЕРЖИВАЮЩИЕ ПОДРАЗДЕЛЕНИЯ", mission.getSupportUnits());
        printStringListIfNotEmpty(sb, "РЕКОМЕНДАЦИИ", mission.getRecommendations());
        printStringListIfNotEmpty(sb, "ИЗВЛЕЧЕННЫЕ АРТЕФАКТЫ", mission.getArtifactsRecovered());
        printStringListIfNotEmpty(sb, "ЗОНЫ ЭВАКУАЦИИ", mission.getEvacuationZones());
        printStringListIfNotEmpty(sb, "ЭФФЕКТЫ СТАТУСА", mission.getStatusEffects());

        if (mission.getNotes() != null && !mission.getNotes().trim().isEmpty()) {
            sb.append("ПРИМЕЧАНИЯ\n");
            sb.append("  ").append(mission.getNotes()).append("\n\n");
        }

        return sb.toString();
    }

    private void printStringListIfNotEmpty(StringBuilder sb, String title, List<String> list) {
        if (list != null && !list.isEmpty()) {
            sb.append(title).append("\n");
            for (String item : list) {
                sb.append("  - ").append(item).append("\n");
            }
            sb.append("\n");
        }
    }
}
