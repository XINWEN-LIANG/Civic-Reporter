package com.example.groupproject_25s1.softwareconstruction.ui.observers;

import android.content.Context;

import com.example.groupproject_25s1.softwareconstruction.ui.models.MunicipalReport;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.List;

public class ReportStatusManager {
    private static ReportStatusManager instance;
    private final List<ReportStatusObserver> observers = new ArrayList<>();
    private final Context applicationContext;

    private ReportStatusManager(Context context) {
        this.applicationContext = context.getApplicationContext();
    }

    public static synchronized ReportStatusManager getInstance(Context context) {
        if (instance == null) {
            instance = new ReportStatusManager(context);
        }
        return instance;
    }

    public void addObserver(ReportStatusObserver observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    public void removeObserver(ReportStatusObserver observer) {
        observers.remove(observer);
    }

    public void updateReportStatus(MunicipalReport report, String newStatus) {
        String oldStatus = report.getStatus();
        report.setStatus(newStatus);

        // 通知所有观察者
        for (ReportStatusObserver observer : observers) {
            observer.onReportStatusChanged(report, oldStatus, newStatus);
        }

        // 更新Firebase数据
        if (report.getId() != null) {
            FirebaseFirestore.getInstance()
                    .collection("reports")
                    .document(report.getId())
                    .update("status", newStatus);
        }
    }

    public void notifyReportSubmitted(MunicipalReport report) {
        // 通知所有观察者
        for (ReportStatusObserver observer : observers) {
            observer.onReportSubmitted(report);
        }
    }

    public void notifyReportStatusChanged(MunicipalReport report, String oldStatus, String newStatus) {
        for (ReportStatusObserver observer : observers) {
            observer.onReportStatusChanged(report, oldStatus, newStatus);
        }
    }
}