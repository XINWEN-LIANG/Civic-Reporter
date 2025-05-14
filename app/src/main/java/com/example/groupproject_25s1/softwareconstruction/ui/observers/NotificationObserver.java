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
                "问题\"" + report.getTitle() + "\"状态已从" + oldStatus + "更新为" + newStatus,
                Toast.LENGTH_SHORT
        ).show();
    }

    @Override
    public void onReportSubmitted(MunicipalReport report) {
        Toast.makeText(
                context,
                "问题\"" + report.getTitle() + "\"已成功提交",
                Toast.LENGTH_SHORT
        ).show();
    }
}