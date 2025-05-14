package com.example.groupproject_25s1.softwareconstruction.ui.problem;

import com.example.groupproject_25s1.R;
import com.example.groupproject_25s1.softwareconstruction.ui.fragments.ProblemProgress;

public class ElectricitySupportDamage implements Problem{

    @Override
    public ProblemProgress ceartProblemProgress() {
        return new ProblemProgress("electricity support damage", R.drawable.electricity_support_damage);
    }
}
