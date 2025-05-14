package com.example.groupproject_25s1.softwareconstruction.ui.problem;

import com.example.groupproject_25s1.R;
import com.example.groupproject_25s1.softwareconstruction.ui.fragments.ProblemProgress;

public class FitnessEquipmentDamage implements Problem{

    @Override
    public ProblemProgress ceartProblemProgress() {
        return new ProblemProgress("fitness equipment damage", R.drawable.fitness_equipment_damage);
    }
}
