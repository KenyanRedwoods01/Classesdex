package com.bingwabitz.minimal.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import android.widget.Spinner;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.bingwabitz.minimal.R;
import com.github.mikephil.charting.charts.LineChart;
import com.google.android.material.switchmaterial.SwitchMaterial;

public final class FragmentTransactionsBinding implements ViewBinding {
    public final SwitchMaterial fraudDetectionToggle;
    private final ScrollView rootView;
    public final LineChart transactionChart;
    public final Spinner transactionTypeSpinner;
    public final RecyclerView transactionsRecycler;

    private FragmentTransactionsBinding(ScrollView scrollView, SwitchMaterial switchMaterial, LineChart lineChart, Spinner spinner, RecyclerView recyclerView) {
        this.rootView = scrollView;
        this.fraudDetectionToggle = switchMaterial;
        this.transactionChart = lineChart;
        this.transactionTypeSpinner = spinner;
        this.transactionsRecycler = recyclerView;
    }

    public ScrollView getRoot() {
        return this.rootView;
    }

    public static FragmentTransactionsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, (ViewGroup) null, false);
    }

    public static FragmentTransactionsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_transactions, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentTransactionsBinding bind(View view) {
        int i = R.id.fraud_detection_toggle;
        SwitchMaterial switchMaterial = (SwitchMaterial) ViewBindings.findChildViewById(view, R.id.fraud_detection_toggle);
        if (switchMaterial != null) {
            i = R.id.transaction_chart;
            LineChart lineChart = (LineChart) ViewBindings.findChildViewById(view, R.id.transaction_chart);
            if (lineChart != null) {
                i = R.id.transaction_type_spinner;
                Spinner spinner = (Spinner) ViewBindings.findChildViewById(view, R.id.transaction_type_spinner);
                if (spinner != null) {
                    i = R.id.transactions_recycler;
                    RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, R.id.transactions_recycler);
                    if (recyclerView != null) {
                        return new FragmentTransactionsBinding((ScrollView) view, switchMaterial, lineChart, spinner, recyclerView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
