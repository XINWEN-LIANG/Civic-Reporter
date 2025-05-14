package com.example.groupproject_25s1.softwareconstruction.ui.problem;

import com.example.groupproject_25s1.R;
import com.example.groupproject_25s1.softwareconstruction.ui.fragments.ProblemProgress;

public class EmergencyButtonDamage implements Problem{
    @Override
    public ProblemProgress ceartProblemProgress() {
        return new ProblemProgress("emergency button damage", R.drawable.emergency_button_damage);
    }
}
