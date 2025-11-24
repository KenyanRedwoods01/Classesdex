package com.bingwabitz.minimal.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.bingwabitz.minimal.R;

public final class ItemAnalyticsAutomationBinding implements ViewBinding {
    public final Button buttonViewDetails;
    public final CardView cardViewAnalyticsAutomation;
    private final CardView rootView;
    public final TextView textViewAnalyticsName;
    public final TextView textViewAverageLatency;
    public final TextView textViewExecutionCount;
    public final TextView textViewLast24h;
    public final View viewLatencyChart;
    public final View viewSuccessRateChart;
    public final View viewThroughputChart;

    private ItemAnalyticsAutomationBinding(CardView cardView, Button button, CardView cardView2, TextView textView, TextView textView2, TextView textView3, TextView textView4, View view, View view2, View view3) {
        this.rootView = cardView;
        this.buttonViewDetails = button;
        this.cardViewAnalyticsAutomation = cardView2;
        this.textViewAnalyticsName = textView;
        this.textViewAverageLatency = textView2;
        this.textViewExecutionCount = textView3;
        this.textViewLast24h = textView4;
        this.viewLatencyChart = view;
        this.viewSuccessRateChart = view2;
        this.viewThroughputChart = view3;
    }

    public CardView getRoot() {
        return this.rootView;
    }

    public static ItemAnalyticsAutomationBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, (ViewGroup) null, false);
    }

    public static ItemAnalyticsAutomationBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.item_analytics_automation, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemAnalyticsAutomationBinding bind(View view) {
        int i = R.id.buttonViewDetails;
        Button button = (Button) ViewBindings.findChildViewById(view, R.id.buttonViewDetails);
        if (button != null) {
            CardView cardView = (CardView) view;
            i = R.id.textViewAnalyticsName;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.textViewAnalyticsName);
            if (textView != null) {
                i = R.id.textViewAverageLatency;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.textViewAverageLatency);
                if (textView2 != null) {
                    i = R.id.textViewExecutionCount;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R.id.textViewExecutionCount);
                    if (textView3 != null) {
                        i = R.id.textViewLast24h;
                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R.id.textViewLast24h);
                        if (textView4 != null) {
                            i = R.id.viewLatencyChart;
                            View findChildViewById = ViewBindings.findChildViewById(view, R.id.viewLatencyChart);
                            if (findChildViewById != null) {
                                i = R.id.viewSuccessRateChart;
                                View findChildViewById2 = ViewBindings.findChildViewById(view, R.id.viewSuccessRateChart);
                                if (findChildViewById2 != null) {
                                    i = R.id.viewThroughputChart;
                                    View findChildViewById3 = ViewBindings.findChildViewById(view, R.id.viewThroughputChart);
                                    if (findChildViewById3 != null) {
                                        return new ItemAnalyticsAutomationBinding(cardView, button, cardView, textView, textView2, textView3, textView4, findChildViewById, findChildViewById2, findChildViewById3);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
