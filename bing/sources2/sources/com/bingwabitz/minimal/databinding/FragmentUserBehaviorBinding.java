package com.bingwabitz.minimal.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.bingwabitz.minimal.R;
import com.github.mikephil.charting.charts.BarChart;

public final class FragmentUserBehaviorBinding implements ViewBinding {
    public final RecyclerView behaviorRecycler;
    public final Spinner behaviorTypeSpinner;
    public final BarChart engagementChart;
    private final ScrollView rootView;
    public final CardView segmentationCard;
    public final TextView segmentationText;

    private FragmentUserBehaviorBinding(ScrollView scrollView, RecyclerView recyclerView, Spinner spinner, BarChart barChart, CardView cardView, TextView textView) {
        this.rootView = scrollView;
        this.behaviorRecycler = recyclerView;
        this.behaviorTypeSpinner = spinner;
        this.engagementChart = barChart;
        this.segmentationCard = cardView;
        this.segmentationText = textView;
    }

    public ScrollView getRoot() {
        return this.rootView;
    }

    public static FragmentUserBehaviorBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, (ViewGroup) null, false);
    }

    public static FragmentUserBehaviorBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_user_behavior, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentUserBehaviorBinding bind(View view) {
        int i = R.id.behavior_recycler;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, R.id.behavior_recycler);
        if (recyclerView != null) {
            i = R.id.behavior_type_spinner;
            Spinner spinner = (Spinner) ViewBindings.findChildViewById(view, R.id.behavior_type_spinner);
            if (spinner != null) {
                i = R.id.engagement_chart;
                BarChart barChart = (BarChart) ViewBindings.findChildViewById(view, R.id.engagement_chart);
                if (barChart != null) {
                    i = R.id.segmentation_card;
                    CardView cardView = (CardView) ViewBindings.findChildViewById(view, R.id.segmentation_card);
                    if (cardView != null) {
                        i = R.id.segmentation_text;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.segmentation_text);
                        if (textView != null) {
                            return new FragmentUserBehaviorBinding((ScrollView) view, recyclerView, spinner, barChart, cardView, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
