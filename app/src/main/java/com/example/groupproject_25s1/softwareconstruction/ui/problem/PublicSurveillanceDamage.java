package com.example.groupproject_25s1.softwareconstruction.ui.problem;

import com.example.groupproject_25s1.R;
import com.example.groupproject_25s1.softwareconstruction.ui.fragments.ProblemProgress;

public class PublicSurveillanceDamage implements Problem{
    @Override
    public ProblemProgress ceartProblemProgress() {
        return new ProblemProgress("public surveillance damage", R.drawable.public_surveillance_damage);
    }
}
