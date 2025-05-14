package com.example.groupproject_25s1.softwareconstruction.ui.logic;

import android.content.Context;
import android.widget.Toast;

import com.example.groupproject_25s1.softwareconstruction.ui.fragments.MapFragment;
import com.example.groupproject_25s1.softwareconstruction.ui.fragments.ReportFragment;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

public class FireStoreSubject implements Subject {


    private FirebaseFirestore dataBaseOfSubject = FirebaseFirestore.getInstance();

    private int checkChange = setCheckChange();

    private boolean whetherChange;

    public static List<Context> listOfUIObserver = new ArrayList<>();

    public static final FireStoreSubject instance = new FireStoreSubject();




    public boolean isChange(){

        Task<QuerySnapshot> setOfData = dataBaseOfSubject.collection("dataToSaved").get();
        setOfData.addOnSuccessListener(set ->
        {
            if (checkChange != set.size() ){
                whetherChange = true;
            }else {

                whetherChange = false;
            }
        });
        return whetherChange;
    }


    public int setCheckChange() {
        Task<QuerySnapshot> setOfData = ReportFragment.dataBase.collection("dataToSaved").get();
        setOfData.addOnSuccessListener(set ->
        {
            checkChange = set.size();
        });
        return checkChange;
    }



    public void addObserver(Context context){

        listOfUIObserver.add(context);

    }

    @Override
    public void sendMessage() {
        for (Context context: listOfUIObserver) {
            Toast.makeText(context, "There is a new problem submitted into database", Toast.LENGTH_SHORT).show();
        }
    }

    public static FireStoreSubject getInstance(){
        return instance;
    }

}
