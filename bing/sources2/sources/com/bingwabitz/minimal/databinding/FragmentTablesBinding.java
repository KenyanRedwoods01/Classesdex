package com.bingwabitz.minimal.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.bingwabitz.minimal.R;
import com.google.android.material.textfield.TextInputEditText;

public final class FragmentTablesBinding implements ViewBinding {
    public final Button exportTableButton;
    private final CoordinatorLayout rootView;
    public final Button sortButton;
    public final LinearLayout tableEmptyState;
    public final RecyclerView tableRecycler;
    public final TextInputEditText tableSearch;

    private FragmentTablesBinding(CoordinatorLayout coordinatorLayout, Button button, Button button2, LinearLayout linearLayout, RecyclerView recyclerView, TextInputEditText textInputEditText) {
        this.rootView = coordinatorLayout;
        this.exportTableButton = button;
        this.sortButton = button2;
        this.tableEmptyState = linearLayout;
        this.tableRecycler = recyclerView;
        this.tableSearch = textInputEditText;
    }

    public CoordinatorLayout getRoot() {
        return this.rootView;
    }

    public static FragmentTablesBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, (ViewGroup) null, false);
    }

    public static FragmentTablesBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_tables, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentTablesBinding bind(View view) {
        int i = R.id.export_table_button;
        Button button = (Button) ViewBindings.findChildViewById(view, R.id.export_table_button);
        if (button != null) {
            i = R.id.sort_button;
            Button button2 = (Button) ViewBindings.findChildViewById(view, R.id.sort_button);
            if (button2 != null) {
                i = R.id.table_empty_state;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.table_empty_state);
                if (linearLayout != null) {
                    i = R.id.table_recycler;
                    RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, R.id.table_recycler);
                    if (recyclerView != null) {
                        i = R.id.table_search;
                        TextInputEditText textInputEditText = (TextInputEditText) ViewBindings.findChildViewById(view, R.id.table_search);
                        if (textInputEditText != null) {
                            return new FragmentTablesBinding((CoordinatorLayout) view, button, button2, linearLayout, recyclerView, textInputEditText);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
