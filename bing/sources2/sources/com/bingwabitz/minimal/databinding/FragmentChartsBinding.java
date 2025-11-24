package com.bingwabitz.minimal.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Spinner;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.bingwabitz.minimal.R;

public final class FragmentChartsBinding implements ViewBinding {
    public final Spinner chartTypeSpinner;
    public final LinearLayout chartsEmptyState;
    public final RecyclerView chartsRecycler;
    public final Button chartsRefresh;
    public final Button exportChartsButton;
    private final CoordinatorLayout rootView;
    public final Spinner timeRangeSpinner;

    private FragmentChartsBinding(CoordinatorLayout coordinatorLayout, Spinner spinner, LinearLayout linearLayout, RecyclerView recyclerView, Button button, Button button2, Spinner spinner2) {
        this.rootView = coordinatorLayout;
        this.chartTypeSpinner = spinner;
        this.chartsEmptyState = linearLayout;
        this.chartsRecycler = recyclerView;
        this.chartsRefresh = button;
        this.exportChartsButton = button2;
        this.timeRangeSpinner = spinner2;
    }

    public CoordinatorLayout getRoot() {
        return this.rootView;
    }

    public static FragmentChartsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, (ViewGroup) null, false);
    }

    public static FragmentChartsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_charts, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentChartsBinding bind(View view) {
        int i = R.id.chart_type_spinner;
        Spinner spinner = (Spinner) ViewBindings.findChildViewById(view, R.id.chart_type_spinner);
        if (spinner != null) {
            i = R.id.charts_empty_state;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.charts_empty_state);
            if (linearLayout != null) {
                i = R.id.charts_recycler;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, R.id.charts_recycler);
                if (recyclerView != null) {
                    i = R.id.charts_refresh;
                    Button button = (Button) ViewBindings.findChildViewById(view, R.id.charts_refresh);
                    if (button != null) {
                        i = R.id.export_charts_button;
                        Button button2 = (Button) ViewBindings.findChildViewById(view, R.id.export_charts_button);
                        if (button2 != null) {
                            i = R.id.time_range_spinner;
                            Spinner spinner2 = (Spinner) ViewBindings.findChildViewById(view, R.id.time_range_spinner);
                            if (spinner2 != null) {
                                return new FragmentChartsBinding((CoordinatorLayout) view, spinner, linearLayout, recyclerView, button, button2, spinner2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
