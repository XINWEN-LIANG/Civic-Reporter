//author@ Chaofan Huo u7845504
package com.example.groupproject_25s1.softwareconstruction.ui.factories;

import com.example.groupproject_25s1.softwareconstruction.ui.models.MunicipalReport;
import com.example.groupproject_25s1.softwareconstruction.ui.models.ProblemReport;
import com.google.android.gms.maps.model.LatLng;

public class ProblemReportFactory implements ReportFactory {
    private final String problemTypeCode;

    public ProblemReportFactory(String problemTypeCode) {
        this.problemTypeCode = problemTypeCode;
    }

    @Override
    public MunicipalReport createReport(String title, LatLng location, String locationAddress, String reporterEmail) {
        return new ProblemReport(title, problemTypeCode, location, locationAddress, reporterEmail);
    }
}