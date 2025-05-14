package com.example.groupproject_25s1.softwareconstruction.ui.problem;

import com.example.groupproject_25s1.R;
import com.example.groupproject_25s1.softwareconstruction.ui.fragments.ProblemProgress;

public class HandrailDamage implements Problem{

    @Override
    public ProblemProgress ceartProblemProgress() {
        return new ProblemProgress("handrail damage", R.drawable.handrail_damage);
    }
}
