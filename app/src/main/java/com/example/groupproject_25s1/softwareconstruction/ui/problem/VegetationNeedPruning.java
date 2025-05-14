package com.example.groupproject_25s1.softwareconstruction.ui.problem;

import com.example.groupproject_25s1.R;
import com.example.groupproject_25s1.softwareconstruction.ui.fragments.ProblemProgress;

public class VegetationNeedPruning implements Problem{
    @Override
    public ProblemProgress ceartProblemProgress() {
        return new ProblemProgress("vegetation need pruning", R.drawable.vegetation_need_pruning);
    }
}
