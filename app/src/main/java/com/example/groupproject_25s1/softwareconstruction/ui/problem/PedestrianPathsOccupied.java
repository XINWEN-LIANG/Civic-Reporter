package com.example.groupproject_25s1.softwareconstruction.ui.problem;

import com.example.groupproject_25s1.R;
import com.example.groupproject_25s1.softwareconstruction.ui.fragments.ProblemProgress;

public class PedestrianPathsOccupied implements Problem{

    @Override
    public ProblemProgress ceartProblemProgress() {
        return new ProblemProgress("pedestrian paths occupied", R.drawable.pedestrian_paths_occupied);
    }
}
