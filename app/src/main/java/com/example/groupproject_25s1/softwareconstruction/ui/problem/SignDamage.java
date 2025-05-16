package com.example.groupproject_25s1.softwareconstruction.ui.problem;

import com.example.groupproject_25s1.R;
import com.example.groupproject_25s1.softwareconstruction.ui.fragments.ProblemProgress;

public class SignDamage implements Problem{
    @Override
    public ProblemProgress ceartProblemProgress() {
        return new ProblemProgress("public drinking water points damage", R.drawable.sign_damage);
    }
}
