package com.example.groupproject_25s1.softwareconstruction.ui.observers;

import android.content.Context;
import android.content.SharedPreferences;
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
        // 简化版本，只使用Toast通知，避免重复通知问题
        // 获取通知设置
        SharedPreferences prefs = context.getSharedPreferences("notification_prefs", Context.MODE_PRIVATE);
        String reportId = report.getId();

        // 如果reportId为null（可能是因为尚未保存到数据库），则使用报告类型作为键
        String notificationKey = "submitted_" + (reportId != null ? reportId : report.getReportType());

        // 检查是否已经显示过该通知
        if (!prefs.getBoolean(notificationKey, false)) {
            // 显示通知
            Toast.makeText(
                    context,
                    "问题\"" + report.getTitle() + "\"已成功提交",
                    Toast.LENGTH_SHORT
            ).show();

            // 标记该通知已显示
            SharedPreferences.Editor editor = prefs.edit();
            editor.putBoolean(notificationKey, true);
            editor.apply();
        }
    }
}