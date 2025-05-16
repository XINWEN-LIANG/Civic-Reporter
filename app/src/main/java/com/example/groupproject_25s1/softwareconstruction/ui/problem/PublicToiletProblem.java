package com.example.groupproject_25s1.softwareconstruction.ui.problem;

import com.example.groupproject_25s1.R;
import com.example.groupproject_25s1.softwareconstruction.ui.fragments.ProblemProgress;

public class PublicToiletProblem implements Problem{
    @Override
    public ProblemProgress ceartProblemProgress() {
        return new ProblemProgress("public toilet problem", R.drawable.public_toilet_problem);
    }
}
