package com.example.groupproject_25s1.softwareconstruction.ui.problem;

import com.example.groupproject_25s1.R;
import com.example.groupproject_25s1.softwareconstruction.ui.fragments.ProblemProgress;

public class FireFightingFacilities implements Problem{

    @Override
    public ProblemProgress ceartProblemProgress() {
        return new ProblemProgress("fire-fighting facilities", R.drawable.fire_fighting_facilities);
    }
}
