//author@ Chaofan Huo u7845504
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
import java.util.HashSet;
import java.util.List;
import java.util.Set;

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
                FireStoreSubject.getInstance().setCheckChange();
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
        if (!listOfUIObserver.contains(context)) {
            listOfUIObserver.add(context);
        }
    }

    @Override
    public void sendMessage(Context contextPage) {

        for (Context context: listOfUIObserver) {
            if (contextPage.equals(context)) {
                Toast.makeText(context, "There is a new problem submitted into database", Toast.LENGTH_SHORT).show();
            }
        }
    }

    public void remove(Context context){
        listOfUIObserver.remove(context);
    }

    public void removeAll(){

        listOfUIObserver = new ArrayList<>();
    }



    public static FireStoreSubject getInstance(){
        return instance;
    }

}
