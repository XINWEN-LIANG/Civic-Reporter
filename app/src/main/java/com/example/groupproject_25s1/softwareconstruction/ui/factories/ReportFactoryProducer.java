//author@ Chaofan Huo u7845504
package com.example.groupproject_25s1.softwareconstruction.ui.factories;

import com.example.groupproject_25s1.softwareconstruction.ui.models.ReportTypeConfig;

import java.util.HashMap;
import java.util.Map;

public class ReportFactoryProducer {
    private static final Map<String, ReportFactory> factoryMap = new HashMap<>();

    static {
        //Set up a factory class for every kind of problem
        String[] problemTypes = {
                "Submit lamp broken",
                "Submit road problem",
                "Submit fitness equipment damage",
                "Submit barrier-free facilities damage",
                "Submit public drinking water points damage",
                "Submit fire-fighting facilities",
                "Submit telephone booth damage",
                "Submit pedestrian paths occupied",
                "Submit public green space damage",
                "Submit drainage system blocked",
                "Submit elevator failure",
                "Submit sign damage",
                "Submit bus station damage"
        };

        for (String displayName : problemTypes) {
            String typeCode = ReportTypeConfig.getTypeCode(displayName);
            factoryMap.put(displayName, new ProblemReportFactory(typeCode));
        }
    }

    public static ReportFactory getFactory(String reportType) {
        return factoryMap.get(reportType);
    }

    public static String[] getSupportedReportTypes() {
        return factoryMap.keySet().toArray(new String[0]);
    }
}