package com.example.groupproject_25s1.softwareconstruction.ui.factories;

import com.example.groupproject_25s1.softwareconstruction.ui.models.MunicipalReport;
import com.google.android.gms.maps.model.LatLng;

public interface ReportFactory {
    MunicipalReport createReport(String title, LatLng location, String locationAddress, String reporterEmail);
}