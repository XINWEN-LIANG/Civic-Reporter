package com.example.groupproject_25s1.softwareconstruction.ui.problem;

import com.example.groupproject_25s1.R;
import com.example.groupproject_25s1.softwareconstruction.ui.fragments.ProblemProgress;

public class RoadProblem implements Problem{
    @Override
    public ProblemProgress ceartProblemProgress() {
        return new ProblemProgress("road problem", R.drawable.road_problem);
    }
}
