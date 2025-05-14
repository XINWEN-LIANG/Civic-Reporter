package com.example.groupproject_25s1.softwareconstruction.ui.observers;

import com.example.groupproject_25s1.softwareconstruction.ui.models.MunicipalReport;

public interface ReportStatusObserver {
    void onReportStatusChanged(MunicipalReport report, String oldStatus, String newStatus);
    void onReportSubmitted(MunicipalReport report);
}