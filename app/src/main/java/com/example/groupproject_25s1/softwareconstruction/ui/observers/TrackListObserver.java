package com.example.groupproject_25s1.softwareconstruction.ui.observers;

import android.util.Log;
import com.example.groupproject_25s1.softwareconstruction.ui.fragments.ProblemProgress;
import com.example.groupproject_25s1.softwareconstruction.ui.fragments.TrackFragment;
import com.example.groupproject_25s1.softwareconstruction.ui.models.MunicipalReport;

public class TrackListObserver implements ReportStatusObserver {
    private static final String TAG = "TrackListObserver";

    @Override
    public void onReportStatusChanged(MunicipalReport report, String oldStatus, String newStatus) {
        // 更新TrackFragment中的问题列表
        for (ProblemProgress problem : TrackFragment.listOfProblem) {
            // 使用sort属性来匹配问题类型
            if (problem.getSort().equals(report.getReportType())) {
                // 使用setSolvedProgress来更新状态 - 这里我们可以根据状态设置不同的进度值
                int progressValue = getProgressValueFromStatus(newStatus);
                problem.setSolvedProgress(progressValue);

                // 记录状态变化
                Log.d(TAG, "The issue status has been updated:" + problem.getSort() +
                        "Progress value:" + progressValue);
                break;
            }
        }

        // 注意：TrackFragment没有直接暴露adapter，
        // 所以我们无法直接通知适配器数据已变更
    }

    @Override
    public void onReportSubmitted(MunicipalReport report) {
        // 创建新的ProblemProgress对象并添加到列表
        ProblemProgress problem = new ProblemProgress(
                report.getReportType(),
                report.getIconResourceId()
        );

        // 设置初始进度值
        problem.setSolvedProgress(0); // 假设0表示刚刚提交的状态

        // 添加到问题列表
        TrackFragment.listOfProblem.add(problem);

        // 记录新问题添加
        Log.d(TAG, "New issue has been added:" + problem.getSort());
    }

    // 辅助方法：根据状态字符串获取对应的进度值
    private int getProgressValueFromStatus(String status) {
        switch (status) {
            case "Submitted": return 0;
            case "Received": return 25;
            case "Processing": return 50;
            case "Resolved": return 75;
            case "Closed": return 100;
            case "Already rejected": return -1;
            default: return 0;
        }
    }
}