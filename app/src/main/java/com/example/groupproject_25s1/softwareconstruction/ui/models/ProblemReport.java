//author@ Chaofan Huo u7845504
package com.example.groupproject_25s1.softwareconstruction.ui.models;

import com.google.android.gms.maps.model.LatLng;

public class ProblemReport extends MunicipalReport {
    private final String problemTypeCode;

    public ProblemReport(String title, String problemTypeCode, LatLng location, String locationAddress, String reporterEmail) {
        super(title, location, locationAddress, reporterEmail);
        this.problemTypeCode = problemTypeCode;
    }

    @Override
    public String getReportType() {
        return problemTypeCode;
    }

    @Override
    public int getIconResourceId() {
        return ReportTypeConfig.TYPE_ICONS.getOrDefault(problemTypeCode, 0);
    }
}