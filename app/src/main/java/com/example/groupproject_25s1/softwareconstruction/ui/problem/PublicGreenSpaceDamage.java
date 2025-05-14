package com.example.groupproject_25s1.softwareconstruction.ui.problem;

import com.example.groupproject_25s1.R;
import com.example.groupproject_25s1.softwareconstruction.ui.fragments.ProblemProgress;

public class PublicGreenSpaceDamage implements Problem{
    @Override
    public ProblemProgress ceartProblemProgress() {
        return new ProblemProgress("public green space damage", R.drawable.public_green_space_damage);
    }
}
