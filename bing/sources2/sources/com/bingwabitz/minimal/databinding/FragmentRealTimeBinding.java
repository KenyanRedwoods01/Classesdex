package com.bingwabitz.minimal.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.bingwabitz.minimal.R;
import com.google.android.material.switchmaterial.SwitchMaterial;

public final class FragmentRealTimeBinding implements ViewBinding {
    public final SwitchMaterial autoUpdateSwitch;
    public final TextView connectionStatus;
    public final LinearLayout realTimeEmptyState;
    public final RecyclerView realTimeRecycler;
    public final RecyclerView realtimeRecycler;
    private final CoordinatorLayout rootView;
    public final Spinner updateFrequencySpinner;

    private FragmentRealTimeBinding(CoordinatorLayout coordinatorLayout, SwitchMaterial switchMaterial, TextView textView, LinearLayout linearLayout, RecyclerView recyclerView, RecyclerView recyclerView2, Spinner spinner) {
        this.rootView = coordinatorLayout;
        this.autoUpdateSwitch = switchMaterial;
        this.connectionStatus = textView;
        this.realTimeEmptyState = linearLayout;
        this.realTimeRecycler = recyclerView;
        this.realtimeRecycler = recyclerView2;
        this.updateFrequencySpinner = spinner;
    }

    public CoordinatorLayout getRoot() {
        return this.rootView;
    }

    public static FragmentRealTimeBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, (ViewGroup) null, false);
    }

    public static FragmentRealTimeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_real_time, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentRealTimeBinding bind(View view) {
        int i = R.id.auto_update_switch;
        SwitchMaterial switchMaterial = (SwitchMaterial) ViewBindings.findChildViewById(view, R.id.auto_update_switch);
        if (switchMaterial != null) {
            i = R.id.connection_status;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.connection_status);
            if (textView != null) {
                i = R.id.real_time_empty_state;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.real_time_empty_state);
                if (linearLayout != null) {
                    i = R.id.real_time_recycler;
                    RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, R.id.real_time_recycler);
                    if (recyclerView != null) {
                        i = R.id.realtime_recycler;
                        RecyclerView recyclerView2 = (RecyclerView) ViewBindings.findChildViewById(view, R.id.realtime_recycler);
                        if (recyclerView2 != null) {
                            i = R.id.update_frequency_spinner;
                            Spinner spinner = (Spinner) ViewBindings.findChildViewById(view, R.id.update_frequency_spinner);
                            if (spinner != null) {
                                return new FragmentRealTimeBinding((CoordinatorLayout) view, switchMaterial, textView, linearLayout, recyclerView, recyclerView2, spinner);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
