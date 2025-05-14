package com.example.groupproject_25s1.softwareconstruction.ui.problem;

import com.example.groupproject_25s1.R;
import com.example.groupproject_25s1.softwareconstruction.ui.fragments.ProblemProgress;

public class DisableEquipmentDamage implements Problem {


    @Override
    public ProblemProgress ceartProblemProgress() {
        return new ProblemProgress("disable equipment damage", R.drawable.disable_equipment_damage);
    }
}
