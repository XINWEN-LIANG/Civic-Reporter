//author@ Chaofan Huo u7845504
package com.example.groupproject_25s1.softwareconstruction.ui.observers;

import android.content.Context;
import android.widget.Toast;

import com.example.groupproject_25s1.softwareconstruction.ui.models.MunicipalReport;

public class NotificationObserver implements ReportStatusObserver {
    private final Context context;

    public NotificationObserver(Context context) {
        this.context = context;
    }

    @Override
    public void onReportStatusChanged(MunicipalReport report, String oldStatus, String newStatus) {
        Toast.makeText(
                context,
                "problem\"" + report.getTitle() + "\"status updated from" + oldStatus + "to" + newStatus,
                Toast.LENGTH_SHORT
        ).show();
    }

    @Override
    public void onReportSubmitted(MunicipalReport report) {
        Toast.makeText(
                context,
                "problem\"" + report.getTitle() + "\"successfully Submitted",
                Toast.LENGTH_SHORT
        ).show();
    }
}