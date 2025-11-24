package com.bingwabitz.minimal.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.bingwabitz.minimal.R;

public final class FragmentBotStatsBinding implements ViewBinding {
    public final FrameLayout botPerformanceChart;
    public final LinearLayout botStatsEmptyState;
    public final RecyclerView botStatsRecycler;
    public final CardView botStatsSummaryCard;
    public final TextView botStatsSummaryText;
    public final Spinner botTypeSpinner;
    private final ScrollView rootView;

    private FragmentBotStatsBinding(ScrollView scrollView, FrameLayout frameLayout, LinearLayout linearLayout, RecyclerView recyclerView, CardView cardView, TextView textView, Spinner spinner) {
        this.rootView = scrollView;
        this.botPerformanceChart = frameLayout;
        this.botStatsEmptyState = linearLayout;
        this.botStatsRecycler = recyclerView;
        this.botStatsSummaryCard = cardView;
        this.botStatsSummaryText = textView;
        this.botTypeSpinner = spinner;
    }

    public ScrollView getRoot() {
        return this.rootView;
    }

    public static FragmentBotStatsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, (ViewGroup) null, false);
    }

    public static FragmentBotStatsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_bot_stats, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentBotStatsBinding bind(View view) {
        int i = R.id.bot_performance_chart;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, R.id.bot_performance_chart);
        if (frameLayout != null) {
            i = R.id.bot_stats_empty_state;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.bot_stats_empty_state);
            if (linearLayout != null) {
                i = R.id.bot_stats_recycler;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, R.id.bot_stats_recycler);
                if (recyclerView != null) {
                    i = R.id.bot_stats_summary_card;
                    CardView cardView = (CardView) ViewBindings.findChildViewById(view, R.id.bot_stats_summary_card);
                    if (cardView != null) {
                        i = R.id.bot_stats_summary_text;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.bot_stats_summary_text);
                        if (textView != null) {
                            i = R.id.bot_type_spinner;
                            Spinner spinner = (Spinner) ViewBindings.findChildViewById(view, R.id.bot_type_spinner);
                            if (spinner != null) {
                                return new FragmentBotStatsBinding((ScrollView) view, frameLayout, linearLayout, recyclerView, cardView, textView, spinner);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
