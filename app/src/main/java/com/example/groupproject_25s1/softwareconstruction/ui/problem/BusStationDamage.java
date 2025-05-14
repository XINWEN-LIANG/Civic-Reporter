package com.example.groupproject_25s1.softwareconstruction.ui.problem;

import com.example.groupproject_25s1.R;
import com.example.groupproject_25s1.softwareconstruction.ui.fragments.ProblemProgress;

public class BusStationDamage implements Problem {

    @Override
    public ProblemProgress ceartProblemProgress() {
        return new ProblemProgress("bus station damage", R.drawable.bus_station_damage);
    }
}
