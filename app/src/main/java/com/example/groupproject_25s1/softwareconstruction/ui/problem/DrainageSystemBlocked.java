package com.example.groupproject_25s1.softwareconstruction.ui.problem;

import com.example.groupproject_25s1.R;
import com.example.groupproject_25s1.softwareconstruction.ui.fragments.ProblemProgress;

public class DrainageSystemBlocked implements Problem{

    @Override
    public ProblemProgress ceartProblemProgress() {
        return new ProblemProgress("drainage system blocked", R.drawable.drainage_system_blocked);
    }
}
