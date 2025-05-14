package com.example.groupproject_25s1.softwareconstruction.ui.problem;

import com.example.groupproject_25s1.R;
import com.example.groupproject_25s1.softwareconstruction.ui.fragments.ProblemProgress;

public class LampBroken implements Problem {

    public LampBroken(){}

    @Override
    public ProblemProgress ceartProblemProgress() {
        return new ProblemProgress("lamp broken", R.drawable.lamp_broken);
    }
}
