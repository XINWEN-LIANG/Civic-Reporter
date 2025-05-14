package com.example.groupproject_25s1.softwareconstruction.ui.problem;

import com.example.groupproject_25s1.R;
import com.example.groupproject_25s1.softwareconstruction.ui.fragments.ProblemProgress;

public class TrafficLightDamage implements Problem{
    @Override
    public ProblemProgress ceartProblemProgress() {
        return new ProblemProgress("traffic light damage", R.drawable.traffic_light_damage);
    }
}
