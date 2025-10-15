package com.group4_onlinebookingtour.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.group4_onlinebookingtour.R;
import com.group4_onlinebookingtour.activities.GuideListActivity;
import com.group4_onlinebookingtour.adapters.TourAdapter;
import com.group4_onlinebookingtour.Database.MyDatabaseHelper;
import com.group4_onlinebookingtour.Model.TourModel;
import com.group4_onlinebookingtour.utils.SessionManager;

import java.util.ArrayList;

public class TourGuideFragment extends Fragment {
    private RecyclerView recyclerViewTours;
    private TourAdapter tourAdapter;
    private MyDatabaseHelper dbHelper;
    private ArrayList<TourModel> tourList;
    private SessionManager sessionManager;

    public TourGuideFragment() {}

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_tour_guide, container, false);

        recyclerViewTours = view.findViewById(R.id.recyclerViewTours);
        dbHelper = new MyDatabaseHelper(requireContext());
        sessionManager = new SessionManager(requireContext());

        int userId = sessionManager.getUserId();
        int roleId = sessionManager.getUserRoleId();

        if (userId == -1 || roleId == -1) { // 🚨 Kiểm tra lỗi session
            Log.e("TourGuideFragment", "⚠ Lỗi: Không lấy được userId hoặc roleId từ SessionManager!");
            return view;
        }

        // 🚨 Kiểm tra xem userId có phải là Guide hợp lệ không
        if (!dbHelper.isUserGuide(userId)) {
            Log.e("TourGuideFragment", "⚠ Lỗi: User ID " + userId + " không phải là hướng dẫn viên!");
            return view;
        }

        Log.d("TourGuideFragment", "📌 User ID: " + userId + " | Role ID: " + roleId);

        loadTours(userId);
        return view;
    }


    private void loadTours(int guideId) {
        tourList = dbHelper.getToursByGuide(guideId);

        if (tourList.isEmpty()) {
            Log.e("TourGuideFragment", "Không có tour nào được tìm thấy cho guide ID: " + guideId);
            return;
        }

        tourAdapter = new TourAdapter(requireContext(), tourList, tour -> {
            Log.d("TourGuideFragment", "📌 Tour ID: " + tour.getId() + " | Guide ID: " + guideId);

            Intent intent = new Intent(requireContext(), GuideListActivity.class);
            intent.putExtra("tour_id", tour.getId());
            intent.putExtra("guide_id", guideId);
            startActivity(intent);
        });

        recyclerViewTours.setLayoutManager(new LinearLayoutManager(requireContext()));
        recyclerViewTours.setAdapter(tourAdapter);
    }

}