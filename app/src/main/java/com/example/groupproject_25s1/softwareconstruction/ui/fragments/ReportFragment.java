package com.example.groupproject_25s1.softwareconstruction.ui.fragments;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.groupproject_25s1.R;
import com.example.groupproject_25s1.softwareconstruction.ui.HomepageActivity;
import com.example.groupproject_25s1.softwareconstruction.ui.logic.Parser;
import com.example.groupproject_25s1.softwareconstruction.ui.logic.Tokenizer;
import com.example.groupproject_25s1.softwareconstruction.ui.logic.Word;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

import com.example.groupproject_25s1.softwareconstruction.ui.factories.ReportFactory;
import com.example.groupproject_25s1.softwareconstruction.ui.factories.ReportFactoryProducer;
import com.example.groupproject_25s1.softwareconstruction.ui.logic.UserSessionManager;
import com.example.groupproject_25s1.softwareconstruction.ui.models.MunicipalReport;
import com.example.groupproject_25s1.softwareconstruction.ui.models.ReportTypeConfig;
import com.example.groupproject_25s1.softwareconstruction.ui.observers.NotificationObserver;
import com.example.groupproject_25s1.softwareconstruction.ui.observers.ReportStatusManager;
import com.example.groupproject_25s1.softwareconstruction.ui.observers.TrackListObserver;

import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;


/**
 * A simple {@link Fragment} subclass.
 * Use the {@link ReportFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class ReportFragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public static  HashMap<String, Integer> order = new HashMap<>();


    private LatLng latLngInReport = MapFragment.latLng;

    private BottomNavigationView bottomNavigationView;


    public static FirebaseFirestore dataBase = FirebaseFirestore.getInstance();

    private ReportStatusManager reportStatusManager;
    private UserSessionManager userSessionManager;



    public ReportFragment() {
        // Required empty public constructor
    }


    public void changeValue(Word word){

    if (word.getWord() != null) {
        for (Map.Entry<String, Integer> group : order.entrySet()) {
            int value = group.getValue();
            if (group.getKey().contains(word.getString())) {
                group.setValue(value + 1);
            }
        }
        changeValue(word.getWord());
    }

    else {
        for (Map.Entry<String, Integer> group : order.entrySet()) {
            int value = group.getValue();
            if (group.getKey().contains(word.getString())) {
                group.setValue(value + 1);
            }
        }
      }
    }

    public String bestString(HashMap<String, Integer> map){
       int best = 0;
       String bestString = "";
        for (Map.Entry<String, Integer> group : map.entrySet()) {

                int value = group.getValue();
                if (value>= best) {
                    best = value;
                    bestString = group.getKey();
                }

        }
        return bestString;


    }




    public String[] address={"Submit lamp broken","Submit road problem","Submit fitness equipment damage",
            "Submit barrier-free facilities damage","Submit public drinking water points damage",
            "Submit fire-fighting facilities","Submit telephone booth damage",
            "Submit pedestrian paths occupied","Submit public green space damage",
            "Submit drainage system blocked","Submit elevator failure","Submit sign damage","Submit bus station damage"};


    public void setTheOrder(){

        for (String s : address) {
            order.put(s, 0);
        }

    }




    public void reSetOrder(){

        for(Map.Entry<String, Integer> group : order.entrySet()){
            group.setValue(0);
        }

    }



    public String getCurrentTime() {
        SimpleDateFormat timeOfSubmitting = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        return timeOfSubmitting.format(new Date());
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment ReportFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static ReportFragment newInstance(String param1, String param2) {
        ReportFragment fragment = new ReportFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        try {
            super.onCreate(savedInstanceState);
            if (getArguments() != null) {
                mParam1 = getArguments().getString(ARG_PARAM1);
                mParam2 = getArguments().getString(ARG_PARAM2);
            }

            // 检查位置信息
            if (MapFragment.latLng == null) {
                Log.e("ReportFragment", "位置信息为空");
                // 可以在这里处理位置为空的情况
            } else {
                latLngInReport = MapFragment.latLng;
                Log.d("ReportFragment", "获取位置: " + latLngInReport);
            }

            setTheOrder();

            // 安全地初始化单例对象
            try {
                reportStatusManager = ReportStatusManager.getInstance(requireContext());
                userSessionManager = UserSessionManager.getInstance(requireContext());

                // 注册观察者
                reportStatusManager.addObserver(new NotificationObserver(requireContext()));
                reportStatusManager.addObserver(new TrackListObserver());
            } catch (Exception e) {
                Log.e("ReportFragment", "初始化单例对象时出错", e);
            }
        } catch (Exception e) {
            Log.e("ReportFragment", "onCreate方法中出错", e);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_report, container, false);
        bottomNavigationView = requireActivity().findViewById(R.id.bottom_navigation);


        Button searchButton = (Button) view.findViewById(R.id.search_button);
        EditText editText = (EditText) view.findViewById(R.id.search_badge);


        ArrayAdapter<String> adapter = new ArrayAdapter<String>(requireContext(), android.R.layout.simple_list_item_1,  new ArrayList<>(Arrays.asList(address)));
        ListView listView = (ListView) view.findViewById(R.id.list_view_problem1);
        listView.setAdapter(adapter);

        searchButton.setOnClickListener(v -> {

         String inputIntent = editText.getText().toString();
            Tokenizer tokenizer = new Tokenizer(getContext(),inputIntent);
            Parser parserOfInput = new Parser(tokenizer);
            Word result = parserOfInput.parseWord();
            if (result != null) {
                changeValue(result);
                HashMap<String, Integer> use = new HashMap<>(order);
                List<String> saveThing = new ArrayList<>();
                List<String> saveThing2 = new ArrayList<>();
                for (Map.Entry<String, Integer> group : use.entrySet()) {
                    if (group.getValue() == 0){
                        saveThing2.add(group.getKey());
                    }
                }
                for (String useless : saveThing2){
                    use.remove(useless);
                }

                while (!use.isEmpty()) {
                    String addToList = bestString(use);
                    saveThing.add(addToList);
                    if (!addToList.equals("")) {
                        use.remove(addToList);
                    }
                }
                address = saveThing.toArray(new String[0]);

               adapter.clear();
               adapter.addAll(saveThing);
               adapter.notifyDataSetChanged();

                reSetOrder();


            }else {
                Toast.makeText(getContext(), "there is not this type.", Toast.LENGTH_SHORT).show();
            }
        });





        TextView location = (TextView) view.findViewById(R.id.location);
        location.setText(MapFragment.locationNow);



        listView.setOnItemClickListener(new AdapterView.OnItemClickListener(){
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Fragment selectedFragment = new TrackFragment();
                String title = "Track";
                requireActivity().setTitle(title);
                requireActivity().getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragment_container, selectedFragment)
                        .commit();

                Marker marker = MapFragment.map.addMarker(new MarkerOptions()
                        .position(latLngInReport)
                        .title("Problem")
                        .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_AZURE)));

                MapFragment.listOfBlueMarkerLatin.add(latLngInReport);

                String problemToSolved = "problem";
                String timeToSolved = getCurrentTime();
                String locationToSolved = MapFragment.locationNow;

                String inTheList = adapter.getItem(position);

                // 原始switch语句处理不同的问题类型和图片
                switch (Objects.requireNonNull(inTheList)) {
                    case "Submit lamp broken": {
                        ProblemProgress problem = new ProblemProgress("lampbroken", R.drawable.lamp);
                        TrackFragment.listOfProblem.add(problem);
                        problemToSolved = "lamp broken";
                        break;
                    }
                    case "Submit road problem": {
                        ProblemProgress problem = new ProblemProgress("roadbroken", R.drawable.roadproblem);
                        TrackFragment.listOfProblem.add(problem);
                        problemToSolved = "road broken";
                        break;
                    }
                    case "Submit fitness equipment damage": {
                        ProblemProgress problem = new ProblemProgress("fitness equipment damage", R.drawable.roadproblem);
                        TrackFragment.listOfProblem.add(problem);
                        problemToSolved = "fitness equipment damage";
                        break;
                    }
                    case "Submit barrier-free facilities damage": {
                        ProblemProgress problem = new ProblemProgress("barrier-free facilities damage", R.drawable.roadproblem);
                        TrackFragment.listOfProblem.add(problem);
                        problemToSolved = "barrier-free facilities damage";
                        break;
                    }
                    case "Submit public drinking water points damage": {
                        ProblemProgress problem = new ProblemProgress("public drinking water points damage", R.drawable.roadproblem);
                        TrackFragment.listOfProblem.add(problem);
                        problemToSolved = "public drinking water points damage";
                        break;
                    }
                    case "Submit fire-fighting facilities": {
                        ProblemProgress problem = new ProblemProgress("fire-fighting facilities", R.drawable.roadproblem);
                        TrackFragment.listOfProblem.add(problem);
                        problemToSolved = "fire-fighting facilities";
                        break;
                    }
                    case "Submit telephone booth damage": {
                        ProblemProgress problem = new ProblemProgress("telephone booth damage", R.drawable.roadproblem);
                        TrackFragment.listOfProblem.add(problem);
                        problemToSolved = "telephone booth damage";
                        break;
                    }
                    case "Submit pedestrian paths occupied": {
                        ProblemProgress problem = new ProblemProgress("pedestrian paths occupied", R.drawable.roadproblem);
                        TrackFragment.listOfProblem.add(problem);
                        problemToSolved = "pedestrian paths occupied";
                        break;
                    }
                    case "Submit drainage system blocked": {
                        ProblemProgress problem = new ProblemProgress("drainage system blocked", R.drawable.roadproblem);
                        TrackFragment.listOfProblem.add(problem);
                        problemToSolved = "drainage system blocked";
                        break;
                    }
                    case "Submit public green space damage": {
                        ProblemProgress problem = new ProblemProgress("public green space damage", R.drawable.roadproblem);
                        TrackFragment.listOfProblem.add(problem);
                        problemToSolved = "public green space damage";
                        break;
                    }
                    case "Submit elevator failure": {
                        ProblemProgress problem = new ProblemProgress("elevator failure", R.drawable.roadproblem);
                        TrackFragment.listOfProblem.add(problem);
                        problemToSolved = "elevator failure";
                        break;
                    }
                    case "Submit bus station damage": {
                        ProblemProgress problem = new ProblemProgress("bus station damage", R.drawable.roadproblem);
                        TrackFragment.listOfProblem.add(problem);
                        problemToSolved = "bus station damage";
                        break;
                    }
                }

                // 使用工厂模式创建报告对象
                ReportFactory factory = ReportFactoryProducer.getFactory(inTheList);
                if (factory != null) {
                    // 获取当前用户
                    String userEmail = userSessionManager.isLoggedIn() ?
                            userSessionManager.getCurrentUserEmail() : "anonymous";

                    // 创建报告
                    MunicipalReport report = factory.createReport(
                            inTheList,
                            latLngInReport,
                            locationToSolved,
                            userEmail
                    );

                    // 保存到Firebase
                    report.saveToFirebase(dataBase, new MunicipalReport.ReportCallback() {
                        @Override
                        public void onSuccess(String reportId) {
                            // 通知观察者
                            reportStatusManager.notifyReportSubmitted(report);
                            // 已在上面处理了UI更新，这里不需要重复
                        }

                        @Override
                        public void onFailure(String errorMessage) {
                            // 报告失败时显示错误信息
                            Toast.makeText(requireContext(), "Report submission error: " + errorMessage, Toast.LENGTH_SHORT).show();
                        }
                    });
                }

                // 保留原有底部导航和UI更新
                bottomNavigationView.setSelectedItemId(R.id.nav_track);

                // 保留原有Firebase数据保存
                Map<String, String> dataToSaved = new HashMap<>();
                dataToSaved.put("Time", timeToSolved);
                dataToSaved.put("Location", locationToSolved);
                dataToSaved.put("Problem", problemToSolved);

                dataBase.collection("dataToSaved").add(dataToSaved);

                dataBase.collection("dataToSaved")
                        .get()
                        .addOnSuccessListener(querySnapshot -> {
                            for (DocumentSnapshot document : querySnapshot.getDocuments()) {
                                Log.d("FirebaseData", document.getData().toString());
                            }
                        });

                Toast.makeText(requireContext(), "You submit successfully", Toast.LENGTH_SHORT).show();
            }
        });
        return view;
    }

    @Override
    public void onResume() {
        super.onResume();

        // 检查已提交问题的状态更新
        checkForStatusUpdates();
    }

    // 添加检查状态更新的方法
    private void checkForStatusUpdates() {
        // 确保用户已登录
        if (!userSessionManager.isLoggedIn()) {
            return;
        }

        // 查询Firebase中的报告
        dataBase.collection("reports")
                .whereEqualTo("reporterEmail", userSessionManager.getCurrentUserEmail())
                .get()
                .addOnSuccessListener(querySnapshot -> {
                    for (DocumentSnapshot document : querySnapshot.getDocuments()) {
                        String reportId = document.getId();
                        String currentStatus = document.getString("status");
                        String reportType = document.getString("type");

                        // 如果status为null，跳过此文档
                        if (currentStatus == null || reportType == null) {
                            continue;
                        }

                        // 检查本地存储的上一次状态
                        android.content.SharedPreferences prefs = requireContext().getSharedPreferences(
                                "report_status_prefs", Context.MODE_PRIVATE);
                        String lastStatus = prefs.getString("status_" + reportId, "");

                        // 如果状态发生变化，通知用户
                        if (!lastStatus.isEmpty() && !lastStatus.equals(currentStatus)) {
                            // 创建一个临时报告对象
                            String title = document.getString("title");
                            Double lat = document.getDouble("latitude");
                            Double lng = document.getDouble("longitude");
                            String location = document.getString("locationAddress");

                            // 确保所有必要字段都存在
                            if (title != null && lat != null && lng != null && location != null) {
                                // 使用工厂创建报告对象
                                ReportFactory factory = ReportFactoryProducer.getFactory("Submit " + reportType);
                                if (factory != null) {
                                    MunicipalReport report = factory.createReport(
                                            title, new LatLng(lat, lng), location,
                                            userSessionManager.getCurrentUserEmail());
                                    report.setId(reportId);

                                    // 通知状态改变
                                    reportStatusManager.notifyReportStatusChanged(report, lastStatus, currentStatus);
                                }
                            }
                        }

                        // 更新本地存储的状态
                        android.content.SharedPreferences.Editor editor = prefs.edit();
                        editor.putString("status_" + reportId, currentStatus);
                        editor.apply();
                    }
                });
    }







}