package com.example.groupproject_25s1.softwareconstruction.ui.problem;

import com.example.groupproject_25s1.R;
import com.example.groupproject_25s1.softwareconstruction.ui.fragments.ProblemProgress;

public class BarrierFreeFacilitiesDamage implements Problem {

    public BarrierFreeFacilitiesDamage(){}
    @Override
    public ProblemProgress ceartProblemProgress() {
        return new ProblemProgress("barrier-free facilities damage", R.drawable.barrier_free_facilities_damage);
    }
}
