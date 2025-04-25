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

import java.util.List;

public class ProgressAdapter extends ArrayAdapter<ProblemProgress> {
    public List<ProblemProgress> progresses;
    public ProgressAdapter(Context word, List<ProblemProgress> progress){
        super(word,0,progress);
        this.progresses = progress;
    }


    public View getView(int numberOfposition, View coverView, ViewGroup parent){
        ProblemProgress list = progresses.get(numberOfposition);
        View view = LayoutInflater.from(getContext()).inflate(R.layout.problem_card, parent, false);


        TextView place = (TextView) view.findViewById(R.id.place);
        place.setText(MapFragment.locationOfPlace);

        ImageView problemImage = (ImageView) view.findViewById(R.id.problem_image);
        TextView problemName = (TextView) view.findViewById(R.id.problem_name);
        problemImage.setImageResource(list.getProblemPictureId());
        problemName.setText(list.getSort());


        ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.progress2);
        progressBar.setMax(100);

        int duration = 10_000;
        int interval = 100;

        new CountDownTimer(duration, interval) {
            public void onTick(long millisUntilFinished) {
                int progress = (int) ((duration - millisUntilFinished) * 100 / duration);
                progressBar.setProgress(progress);
            }
            public void onFinish() {
                progressBar.setProgress(100);
                problemName.setText(list.getSort()+"   Solved");
            }
        }.start();


        return view;
    }





}