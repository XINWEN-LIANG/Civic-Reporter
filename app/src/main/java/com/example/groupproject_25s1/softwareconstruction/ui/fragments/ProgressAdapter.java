//author@ Chaofan Huo u7845504
package com.example.groupproject_25s1.softwareconstruction.ui.fragments;

import android.content.Context;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.example.groupproject_25s1.R;//mark
import com.google.android.gms.maps.model.LatLng;

import java.util.List;

public class ProgressAdapter extends ArrayAdapter<ProblemProgress> {
    public List<ProblemProgress> progresses;


    public ProgressAdapter(Context word, List<ProblemProgress> progress){
        super(word,0,progress);
        this.progresses = progress;
    }


    public View getView(int numberOfposition, View coverView, ViewGroup parent) {
        ProblemProgress list = progresses.get(numberOfposition);


        View view = LayoutInflater.from(getContext()).inflate(R.layout.problem_card, parent, false);


        if (numberOfposition <= MapFragment.listOfLocationOfPlace.size()) {
            String newLocation = MapFragment.listOfLocationOfPlace.get(numberOfposition);


            TextView place = (TextView) view.findViewById(R.id.place);
            place.setText(newLocation);

            ImageView problemImage = (ImageView) view.findViewById(R.id.problem_image);
            TextView problemName = (TextView) view.findViewById(R.id.problem_name);
            problemImage.setImageResource(list.getProblemPictureId());
            problemName.setText(list.getSort());


            ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.progress2);
            progressBar.setMax(100);

            progressBar.setProgress(list.getSolvedProgress());


            int duration = 20_000;
            int interval = 100;

            int timeHavePassed = (int) (duration * list.getSolvedProgress() / 100.0);

            new CountDownTimer(duration, interval) {
                public void onTick(long millisUntilFinished) {
                    int progress = (int) ((duration - millisUntilFinished + timeHavePassed) * 100 / duration);
                    progressBar.setProgress(progress);
                    list.setSolvedProgress(progress);
                    problemName.setText(list.getSort() + " dispatching task");
                    if (progress >= 33){
                        problemName.setText(list.getSort() + " under processing");
                    }
                }

                public void onFinish() {
                    progressBar.setProgress(100);
                    list.setSolvedProgress(100);
                    problemName.setText(list.getSort() + "   Solved");

                    if (MapFragment.listOfLatinToRecord != null
                            && numberOfposition < MapFragment.listOfLatinToRecord.size()) {
                        MapFragment.listOfBlueMarkerLatin.remove(MapFragment.listOfLatinToRecord.get(numberOfposition));
                    }
                }
            }.start();


            if (list.getSolvedProgress() == 100) {
                problemName.setText(list.getSort() + "   Solved");
            }
        }


            return view;
        }



}