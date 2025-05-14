package com.example.groupproject_25s1.softwareconstruction.ui.fragments;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.TextView;

import com.example.groupproject_25s1.R;
import com.example.groupproject_25s1.softwareconstruction.ui.logic.FireStoreSubject;
import com.example.groupproject_25s1.softwareconstruction.ui.logic.Observer;

import java.util.ArrayList;
import java.util.List;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link TrackFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class TrackFragment extends Fragment implements Observer {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public static List<ProblemProgress> listOfProblem = new ArrayList<>();


    @Override
    public void become() {
        FireStoreSubject.getInstance().addObserver(requireContext());
    }

    public TrackFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment TrackFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static TrackFragment newInstance(String param1, String param2) {
        TrackFragment fragment = new TrackFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {


        become();


        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_track, container, false);


        TextView textView =(TextView) view.findViewById(R.id.textToRemind);
        ProgressAdapter progressAdapter = new ProgressAdapter(requireContext(), listOfProblem);
        ListView listView = (ListView) view.findViewById(R.id.list_view_problem2);
        listView.setEmptyView(textView);
        listView.setAdapter(progressAdapter);



        return view;
    }
}