package com.bingwabitz.minimal.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.bingwabitz.minimal.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public final class FragmentServiceHealthBinding implements ViewBinding {
    public final CardView healthAlertCard;
    public final TextView healthAlertText;
    public final FloatingActionButton healthRefreshButton;
    public final Spinner healthStatusSpinner;
    private final ScrollView rootView;
    public final LinearLayout serviceHealthEmptyState;
    public final RecyclerView serviceHealthRecycler;

    private FragmentServiceHealthBinding(ScrollView scrollView, CardView cardView, TextView textView, FloatingActionButton floatingActionButton, Spinner spinner, LinearLayout linearLayout, RecyclerView recyclerView) {
        this.rootView = scrollView;
        this.healthAlertCard = cardView;
        this.healthAlertText = textView;
        this.healthRefreshButton = floatingActionButton;
        this.healthStatusSpinner = spinner;
        this.serviceHealthEmptyState = linearLayout;
        this.serviceHealthRecycler = recyclerView;
    }

    public ScrollView getRoot() {
        return this.rootView;
    }

    public static FragmentServiceHealthBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, (ViewGroup) null, false);
    }

    public static FragmentServiceHealthBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_service_health, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentServiceHealthBinding bind(View view) {
        int i = R.id.health_alert_card;
        CardView cardView = (CardView) ViewBindings.findChildViewById(view, R.id.health_alert_card);
        if (cardView != null) {
            i = R.id.health_alert_text;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.health_alert_text);
            if (textView != null) {
                i = R.id.health_refresh_button;
                FloatingActionButton floatingActionButton = (FloatingActionButton) ViewBindings.findChildViewById(view, R.id.health_refresh_button);
                if (floatingActionButton != null) {
                    i = R.id.health_status_spinner;
                    Spinner spinner = (Spinner) ViewBindings.findChildViewById(view, R.id.health_status_spinner);
                    if (spinner != null) {
                        i = R.id.service_health_empty_state;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.service_health_empty_state);
                        if (linearLayout != null) {
                            i = R.id.service_health_recycler;
                            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, R.id.service_health_recycler);
                            if (recyclerView != null) {
                                return new FragmentServiceHealthBinding((ScrollView) view, cardView, textView, floatingActionButton, spinner, linearLayout, recyclerView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
