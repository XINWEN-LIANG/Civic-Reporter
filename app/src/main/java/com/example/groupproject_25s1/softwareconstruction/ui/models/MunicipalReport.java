package com.example.groupproject_25s1.softwareconstruction.ui.models;

import com.google.android.gms.maps.model.LatLng;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public abstract class MunicipalReport {
    protected String id;
    protected String title;
    protected LatLng location;
    protected String locationAddress;
    protected String reporterEmail;
    protected Date createdAt;
    protected String status;

    public MunicipalReport(String title, LatLng location, String locationAddress, String reporterEmail) {
        this.title = title;
        this.location = location;
        this.locationAddress = locationAddress;
        this.reporterEmail = reporterEmail;
        this.createdAt = new Date();
        this.status = "已提交";
    }

    // 获取问题类型
    public abstract String getReportType();

    // 获取问题图标资源ID
    public abstract int getIconResourceId();

    // 保存报告到Firebase
    public void saveToFirebase(FirebaseFirestore db, final ReportCallback callback) {
        Map<String, Object> reportData = new HashMap<>();
        reportData.put("type", getReportType());
        reportData.put("title", title);
        reportData.put("latitude", location.latitude);
        reportData.put("longitude", location.longitude);
        reportData.put("locationAddress", locationAddress);
        reportData.put("reporterEmail", reporterEmail);
        reportData.put("createdAt", createdAt);
        reportData.put("status", status);

        db.collection("reports")
                .add(reportData)
                .addOnSuccessListener(documentReference -> {
                    this.id = documentReference.getId();
                    if (callback != null) {
                        callback.onSuccess(this.id);
                    }
                })
                .addOnFailureListener(e -> {
                    if (callback != null) {
                        callback.onFailure(e.getMessage());
                    }
                });
    }

    // Getter和Setter方法
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public LatLng getLocation() {
        return location;
    }

    public String getLocationAddress() {
        return locationAddress;
    }

    public String getReporterEmail() {
        return reporterEmail;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // 回调接口
    public interface ReportCallback {
        void onSuccess(String reportId);
        void onFailure(String errorMessage);
    }
}