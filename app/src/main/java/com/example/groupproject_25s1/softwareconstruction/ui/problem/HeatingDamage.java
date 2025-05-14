package com.example.groupproject_25s1.softwareconstruction.ui.problem;

import com.example.groupproject_25s1.R;
import com.example.groupproject_25s1.softwareconstruction.ui.fragments.ProblemProgress;

public class HeatingDamage implements Problem{

    @Override
    public ProblemProgress ceartProblemProgress() {
        return new ProblemProgress("heating damage", R.drawable.heating_damage);
    }
}
