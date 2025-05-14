package com.example.groupproject_25s1.softwareconstruction.ui.models;

import com.example.groupproject_25s1.R;

import java.util.HashMap;
import java.util.Map;

public class ReportTypeConfig {
    // 问题类型到图标资源ID的映射
    public static final Map<String, Integer> TYPE_ICONS = new HashMap<>();

    static {
        // 初始化问题类型的图标
        TYPE_ICONS.put("lamp_broken", R.drawable.lamp);
        TYPE_ICONS.put("road_problem", R.drawable.roadproblem);
        TYPE_ICONS.put("fitness_equipment_damage", R.drawable.roadproblem);
        TYPE_ICONS.put("barrier_free_facilities_damage", R.drawable.roadproblem);
        TYPE_ICONS.put("public_drinking_water_damage", R.drawable.roadproblem);
        TYPE_ICONS.put("fire_fighting_facilities", R.drawable.roadproblem);
        TYPE_ICONS.put("telephone_booth_damage", R.drawable.roadproblem);
        TYPE_ICONS.put("pedestrian_paths_occupied", R.drawable.roadproblem);
        TYPE_ICONS.put("public_green_space_damage", R.drawable.roadproblem);
        TYPE_ICONS.put("drainage_system_blocked", R.drawable.roadproblem);
        TYPE_ICONS.put("elevator_failure", R.drawable.roadproblem);
        TYPE_ICONS.put("sign_damage", R.drawable.roadproblem);
        TYPE_ICONS.put("bus_station_damage", R.drawable.roadproblem);
    }

    // 将显示名称转换为代码
    public static String getTypeCode(String displayName) {
        switch (displayName) {
            case "Submit lamp broken": return "lamp_broken";
            case "Submit road problem": return "road_problem";
            case "Submit fitness equipment damage": return "fitness_equipment_damage";
            case "Submit barrier-free facilities damage": return "barrier_free_facilities_damage";
            case "Submit public drinking water points damage": return "public_drinking_water_damage";
            case "Submit fire-fighting facilities": return "fire_fighting_facilities";
            case "Submit telephone booth damage": return "telephone_booth_damage";
            case "Submit pedestrian paths occupied": return "pedestrian_paths_occupied";
            case "Submit public green space damage": return "public_green_space_damage";
            case "Submit drainage system blocked": return "drainage_system_blocked";
            case "Submit elevator failure": return "elevator_failure";
            case "Submit sign damage": return "sign_damage";
            case "Submit bus station damage": return "bus_station_damage";
            default: return "unknown";
        }
    }
}