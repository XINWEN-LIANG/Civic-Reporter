package com.example.groupproject_25s1.softwareconstruction.ui.problem;

import com.example.groupproject_25s1.R;
import com.example.groupproject_25s1.softwareconstruction.ui.fragments.ProblemProgress;

public class AnimalWasteNotCleanedUp implements Problem {

    public AnimalWasteNotCleanedUp(){}
    @Override
    public ProblemProgress ceartProblemProgress() {
        return new ProblemProgress("animal waste not cleaned up", R.drawable.animal_waste_not_cleaned_up);
    }
}
