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

public class ProgressAdapterForData extends ArrayAdapter<ProblemProgressForData> {
    public List<ProblemProgressForData> progresses;



    public ProgressAdapterForData(Context word, List<ProblemProgressForData> progress){
        super(word,0,progress);
        this.progresses = progress;
    }


    public View getView(int numberOfposition, View coverView, ViewGroup parent){
        ProblemProgressForData list = progresses.get(numberOfposition);


        View view = LayoutInflater.from(getContext()).inflate(R.layout.problem_card_for_data, parent, false);



        ImageView problemImage = (ImageView) view.findViewById(R.id.problem_image);
        TextView problemName = (TextView) view.findViewById(R.id.problem_name);
        TextView time = (TextView) view.findViewById(R.id.timeToRecord);
        TextView location = (TextView) view.findViewById(R.id.place);
        problemImage.setImageResource(list.getProblemPictureId());
        problemName.setText(list.getSort());
        time.setText(list.getTime());
        location.setText(list.getLocation());


        return view;
    }





}