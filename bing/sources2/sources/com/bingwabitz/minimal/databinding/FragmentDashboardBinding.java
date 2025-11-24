package com.bingwabitz.minimal.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.bingwabitz.minimal.R;

public final class FragmentDashboardBinding implements ViewBinding {
    public final RecyclerView dashboardChartsRecycler;
    public final RelativeLayout dashboardLoading;
    public final RecyclerView dashboardMetricsRecycler;
    public final Button dashboardRefresh;
    public final CardView dashboardSummaryCard;
    private final ScrollView rootView;

    private FragmentDashboardBinding(ScrollView scrollView, RecyclerView recyclerView, RelativeLayout relativeLayout, RecyclerView recyclerView2, Button button, CardView cardView) {
        this.rootView = scrollView;
        this.dashboardChartsRecycler = recyclerView;
        this.dashboardLoading = relativeLayout;
        this.dashboardMetricsRecycler = recyclerView2;
        this.dashboardRefresh = button;
        this.dashboardSummaryCard = cardView;
    }

    public ScrollView getRoot() {
        return this.rootView;
    }

    public static FragmentDashboardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, (ViewGroup) null, false);
    }

    public static FragmentDashboardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_dashboard, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentDashboardBinding bind(View view) {
        int i = R.id.dashboard_charts_recycler;
        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, R.id.dashboard_charts_recycler);
        if (recyclerView != null) {
            i = R.id.dashboard_loading;
            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, R.id.dashboard_loading);
            if (relativeLayout != null) {
                i = R.id.dashboard_metrics_recycler;
                RecyclerView recyclerView2 = (RecyclerView) ViewBindings.findChildViewById(view, R.id.dashboard_metrics_recycler);
                if (recyclerView2 != null) {
                    i = R.id.dashboard_refresh;
                    Button button = (Button) ViewBindings.findChildViewById(view, R.id.dashboard_refresh);
                    if (button != null) {
                        i = R.id.dashboard_summary_card;
                        CardView cardView = (CardView) ViewBindings.findChildViewById(view, R.id.dashboard_summary_card);
                        if (cardView != null) {
                            return new FragmentDashboardBinding((ScrollView) view, recyclerView, relativeLayout, recyclerView2, button, cardView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
