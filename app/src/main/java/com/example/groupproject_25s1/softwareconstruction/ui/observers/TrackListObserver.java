//author@ Chaofan Huo u7845504
package com.example.groupproject_25s1.softwareconstruction.ui.observers;

import android.util.Log;
import com.example.groupproject_25s1.softwareconstruction.ui.fragments.ProblemProgress;
import com.example.groupproject_25s1.softwareconstruction.ui.fragments.TrackFragment;
import com.example.groupproject_25s1.softwareconstruction.ui.models.MunicipalReport;

public class TrackListObserver implements ReportStatusObserver {
    private static final String TAG = "TrackListObserver";

    @Override
    public void onReportStatusChanged(MunicipalReport report, String oldStatus, String newStatus) {
        for (ProblemProgress problem : TrackFragment.listOfProblem) {
            if (problem.getSort().equals(report.getReportType())) {
                int progressValue = getProgressValueFromStatus(newStatus);
                problem.setSolvedProgress(progressValue);

                Log.d(TAG, "Problem status updated: " + problem.getSort() +
                        " Progress value: " + progressValue);
                break;
            }
        }


    }

    @Override
    public void onReportSubmitted(MunicipalReport report) {
        ProblemProgress problem = new ProblemProgress(
                report.getReportType(),
                report.getIconResourceId()
        );

        problem.setSolvedProgress(0);

        TrackFragment.listOfProblem.add(problem);

        // Log new problem addition
        Log.d(TAG, "New problem added: " + problem.getSort());
    }

    // Helper method: get progress value from status string
    private int getProgressValueFromStatus(String status) {
        switch (status) {
            case "Submitted": return 0;
            case "Received": return 25;
            case "In Progress": return 50;
            case "Resolved": return 75;
            case "Closed": return 100;
            case "Rejected": return -1;
            default: return 0;
        }
    }
}