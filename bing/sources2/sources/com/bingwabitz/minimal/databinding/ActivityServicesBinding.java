package com.bingwabitz.minimal.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.bingwabitz.minimal.R;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.textfield.TextInputEditText;

public final class ActivityServicesBinding implements ViewBinding {
    public final BottomNavigationView bottomNavigation;
    public final MaterialButton buttonClearFilters;
    public final MaterialButton buttonRefreshStatus;
    public final Chip chipActive;
    public final Chip chipAll;
    public final Chip chipCritical;
    public final Chip chipErrors;
    public final ChipGroup chipGroupFilters;
    public final TextInputEditText editTextSearch;
    public final FloatingActionButton fabAddService;
    public final ImageView imageViewSort;
    public final ImageView imageViewStatusIndicator;
    public final ImageView imageViewViewMode;
    public final LinearLayout layoutEmptyState;
    public final LinearLayout layoutLoading;
    public final RecyclerView recyclerViewServices;
    private final CoordinatorLayout rootView;
    public final SwipeRefreshLayout swipeRefreshLayout;
    public final TextView textViewActiveServices;
    public final TextView textViewErrorServices;
    public final TextView textViewOverallStatus;
    public final TextView textViewTotalServices;
    public final MaterialToolbar toolbar;
    public final View viewStatusIndicator;

    private ActivityServicesBinding(CoordinatorLayout coordinatorLayout, BottomNavigationView bottomNavigationView, MaterialButton materialButton, MaterialButton materialButton2, Chip chip, Chip chip2, Chip chip3, Chip chip4, ChipGroup chipGroup, TextInputEditText textInputEditText, FloatingActionButton floatingActionButton, ImageView imageView, ImageView imageView2, ImageView imageView3, LinearLayout linearLayout, LinearLayout linearLayout2, RecyclerView recyclerView, SwipeRefreshLayout swipeRefreshLayout2, TextView textView, TextView textView2, TextView textView3, TextView textView4, MaterialToolbar materialToolbar, View view) {
        this.rootView = coordinatorLayout;
        this.bottomNavigation = bottomNavigationView;
        this.buttonClearFilters = materialButton;
        this.buttonRefreshStatus = materialButton2;
        this.chipActive = chip;
        this.chipAll = chip2;
        this.chipCritical = chip3;
        this.chipErrors = chip4;
        this.chipGroupFilters = chipGroup;
        this.editTextSearch = textInputEditText;
        this.fabAddService = floatingActionButton;
        this.imageViewSort = imageView;
        this.imageViewStatusIndicator = imageView2;
        this.imageViewViewMode = imageView3;
        this.layoutEmptyState = linearLayout;
        this.layoutLoading = linearLayout2;
        this.recyclerViewServices = recyclerView;
        this.swipeRefreshLayout = swipeRefreshLayout2;
        this.textViewActiveServices = textView;
        this.textViewErrorServices = textView2;
        this.textViewOverallStatus = textView3;
        this.textViewTotalServices = textView4;
        this.toolbar = materialToolbar;
        this.viewStatusIndicator = view;
    }

    public CoordinatorLayout getRoot() {
        return this.rootView;
    }

    public static ActivityServicesBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, (ViewGroup) null, false);
    }

    public static ActivityServicesBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_services, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityServicesBinding bind(View view) {
        View view2 = view;
        int i = R.id.bottomNavigation;
        BottomNavigationView bottomNavigationView = (BottomNavigationView) ViewBindings.findChildViewById(view2, R.id.bottomNavigation);
        if (bottomNavigationView != null) {
            i = R.id.buttonClearFilters;
            MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(view2, R.id.buttonClearFilters);
            if (materialButton != null) {
                i = R.id.buttonRefreshStatus;
                MaterialButton materialButton2 = (MaterialButton) ViewBindings.findChildViewById(view2, R.id.buttonRefreshStatus);
                if (materialButton2 != null) {
                    i = R.id.chipActive;
                    Chip chip = (Chip) ViewBindings.findChildViewById(view2, R.id.chipActive);
                    if (chip != null) {
                        i = R.id.chipAll;
                        Chip chip2 = (Chip) ViewBindings.findChildViewById(view2, R.id.chipAll);
                        if (chip2 != null) {
                            i = R.id.chipCritical;
                            Chip chip3 = (Chip) ViewBindings.findChildViewById(view2, R.id.chipCritical);
                            if (chip3 != null) {
                                i = R.id.chipErrors;
                                Chip chip4 = (Chip) ViewBindings.findChildViewById(view2, R.id.chipErrors);
                                if (chip4 != null) {
                                    i = R.id.chipGroupFilters;
                                    ChipGroup chipGroup = (ChipGroup) ViewBindings.findChildViewById(view2, R.id.chipGroupFilters);
                                    if (chipGroup != null) {
                                        i = R.id.editTextSearch;
                                        TextInputEditText textInputEditText = (TextInputEditText) ViewBindings.findChildViewById(view2, R.id.editTextSearch);
                                        if (textInputEditText != null) {
                                            i = R.id.fabAddService;
                                            FloatingActionButton floatingActionButton = (FloatingActionButton) ViewBindings.findChildViewById(view2, R.id.fabAddService);
                                            if (floatingActionButton != null) {
                                                i = R.id.imageViewSort;
                                                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view2, R.id.imageViewSort);
                                                if (imageView != null) {
                                                    i = R.id.imageViewStatusIndicator;
                                                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view2, R.id.imageViewStatusIndicator);
                                                    if (imageView2 != null) {
                                                        i = R.id.imageViewViewMode;
                                                        ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view2, R.id.imageViewViewMode);
                                                        if (imageView3 != null) {
                                                            i = R.id.layoutEmptyState;
                                                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view2, R.id.layoutEmptyState);
                                                            if (linearLayout != null) {
                                                                i = R.id.layoutLoading;
                                                                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view2, R.id.layoutLoading);
                                                                if (linearLayout2 != null) {
                                                                    i = R.id.recyclerViewServices;
                                                                    RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view2, R.id.recyclerViewServices);
                                                                    if (recyclerView != null) {
                                                                        i = R.id.swipeRefreshLayout;
                                                                        SwipeRefreshLayout swipeRefreshLayout2 = (SwipeRefreshLayout) ViewBindings.findChildViewById(view2, R.id.swipeRefreshLayout);
                                                                        if (swipeRefreshLayout2 != null) {
                                                                            i = R.id.textViewActiveServices;
                                                                            TextView textView = (TextView) ViewBindings.findChildViewById(view2, R.id.textViewActiveServices);
                                                                            if (textView != null) {
                                                                                i = R.id.textViewErrorServices;
                                                                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view2, R.id.textViewErrorServices);
                                                                                if (textView2 != null) {
                                                                                    i = R.id.textViewOverallStatus;
                                                                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view2, R.id.textViewOverallStatus);
                                                                                    if (textView3 != null) {
                                                                                        i = R.id.textViewTotalServices;
                                                                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view2, R.id.textViewTotalServices);
                                                                                        if (textView4 != null) {
                                                                                            i = R.id.toolbar;
                                                                                            MaterialToolbar materialToolbar = (MaterialToolbar) ViewBindings.findChildViewById(view2, R.id.toolbar);
                                                                                            if (materialToolbar != null) {
                                                                                                i = R.id.viewStatusIndicator;
                                                                                                View findChildViewById = ViewBindings.findChildViewById(view2, R.id.viewStatusIndicator);
                                                                                                if (findChildViewById != null) {
                                                                                                    return new ActivityServicesBinding((CoordinatorLayout) view2, bottomNavigationView, materialButton, materialButton2, chip, chip2, chip3, chip4, chipGroup, textInputEditText, floatingActionButton, imageView, imageView2, imageView3, linearLayout, linearLayout2, recyclerView, swipeRefreshLayout2, textView, textView2, textView3, textView4, materialToolbar, findChildViewById);
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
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
