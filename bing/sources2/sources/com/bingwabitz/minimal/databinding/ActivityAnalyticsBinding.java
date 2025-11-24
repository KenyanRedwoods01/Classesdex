package com.bingwabitz.minimal.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AutoCompleteTextView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager2.widget.ViewPager2;
import com.bingwabitz.minimal.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.google.android.material.tabs.TabLayout;

public final class ActivityAnalyticsBinding implements ViewBinding {
    public final DrawerLayout analyticsDrawerLayout;
    public final NavigationView analyticsNavigationView;
    public final SwipeRefreshLayout analyticsRefresh;
    public final SearchView analyticsSearch;
    public final TabLayout analyticsTabs;
    public final Toolbar analyticsToolbar;
    public final ViewPager2 analyticsViewpager;
    public final SwitchMaterial autoRefreshSwitch;
    public final SwitchMaterial darkModeSwitch;
    public final AutoCompleteTextView dateRangeSpinner;
    public final LinearLayout emptyView;
    public final LinearLayout errorView;
    public final FloatingActionButton exportFab;
    public final AutoCompleteTextView filterSpinner;
    public final ProgressBar loadingProgress;
    public final SwitchMaterial notificationsSwitch;
    public final SwitchMaterial realtimeSwitch;
    public final MaterialButton retryButton;
    private final DrawerLayout rootView;

    private ActivityAnalyticsBinding(DrawerLayout drawerLayout, DrawerLayout drawerLayout2, NavigationView navigationView, SwipeRefreshLayout swipeRefreshLayout, SearchView searchView, TabLayout tabLayout, Toolbar toolbar, ViewPager2 viewPager2, SwitchMaterial switchMaterial, SwitchMaterial switchMaterial2, AutoCompleteTextView autoCompleteTextView, LinearLayout linearLayout, LinearLayout linearLayout2, FloatingActionButton floatingActionButton, AutoCompleteTextView autoCompleteTextView2, ProgressBar progressBar, SwitchMaterial switchMaterial3, SwitchMaterial switchMaterial4, MaterialButton materialButton) {
        this.rootView = drawerLayout;
        this.analyticsDrawerLayout = drawerLayout2;
        this.analyticsNavigationView = navigationView;
        this.analyticsRefresh = swipeRefreshLayout;
        this.analyticsSearch = searchView;
        this.analyticsTabs = tabLayout;
        this.analyticsToolbar = toolbar;
        this.analyticsViewpager = viewPager2;
        this.autoRefreshSwitch = switchMaterial;
        this.darkModeSwitch = switchMaterial2;
        this.dateRangeSpinner = autoCompleteTextView;
        this.emptyView = linearLayout;
        this.errorView = linearLayout2;
        this.exportFab = floatingActionButton;
        this.filterSpinner = autoCompleteTextView2;
        this.loadingProgress = progressBar;
        this.notificationsSwitch = switchMaterial3;
        this.realtimeSwitch = switchMaterial4;
        this.retryButton = materialButton;
    }

    public DrawerLayout getRoot() {
        return this.rootView;
    }

    public static ActivityAnalyticsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, (ViewGroup) null, false);
    }

    public static ActivityAnalyticsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_analytics, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityAnalyticsBinding bind(View view) {
        View view2 = view;
        DrawerLayout drawerLayout = (DrawerLayout) view2;
        int i = R.id.analytics_navigation_view;
        NavigationView navigationView = (NavigationView) ViewBindings.findChildViewById(view2, R.id.analytics_navigation_view);
        if (navigationView != null) {
            i = R.id.analytics_refresh;
            SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) ViewBindings.findChildViewById(view2, R.id.analytics_refresh);
            if (swipeRefreshLayout != null) {
                i = R.id.analytics_search;
                SearchView searchView = (SearchView) ViewBindings.findChildViewById(view2, R.id.analytics_search);
                if (searchView != null) {
                    i = R.id.analytics_tabs;
                    TabLayout tabLayout = (TabLayout) ViewBindings.findChildViewById(view2, R.id.analytics_tabs);
                    if (tabLayout != null) {
                        i = R.id.analytics_toolbar;
                        Toolbar toolbar = (Toolbar) ViewBindings.findChildViewById(view2, R.id.analytics_toolbar);
                        if (toolbar != null) {
                            i = R.id.analytics_viewpager;
                            ViewPager2 viewPager2 = (ViewPager2) ViewBindings.findChildViewById(view2, R.id.analytics_viewpager);
                            if (viewPager2 != null) {
                                i = R.id.auto_refresh_switch;
                                SwitchMaterial switchMaterial = (SwitchMaterial) ViewBindings.findChildViewById(view2, R.id.auto_refresh_switch);
                                if (switchMaterial != null) {
                                    i = R.id.dark_mode_switch;
                                    SwitchMaterial switchMaterial2 = (SwitchMaterial) ViewBindings.findChildViewById(view2, R.id.dark_mode_switch);
                                    if (switchMaterial2 != null) {
                                        i = R.id.date_range_spinner;
                                        AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) ViewBindings.findChildViewById(view2, R.id.date_range_spinner);
                                        if (autoCompleteTextView != null) {
                                            i = R.id.empty_view;
                                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view2, R.id.empty_view);
                                            if (linearLayout != null) {
                                                i = R.id.error_view;
                                                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view2, R.id.error_view);
                                                if (linearLayout2 != null) {
                                                    i = R.id.export_fab;
                                                    FloatingActionButton floatingActionButton = (FloatingActionButton) ViewBindings.findChildViewById(view2, R.id.export_fab);
                                                    if (floatingActionButton != null) {
                                                        i = R.id.filter_spinner;
                                                        AutoCompleteTextView autoCompleteTextView2 = (AutoCompleteTextView) ViewBindings.findChildViewById(view2, R.id.filter_spinner);
                                                        if (autoCompleteTextView2 != null) {
                                                            i = R.id.loading_progress;
                                                            ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view2, R.id.loading_progress);
                                                            if (progressBar != null) {
                                                                i = R.id.notifications_switch;
                                                                SwitchMaterial switchMaterial3 = (SwitchMaterial) ViewBindings.findChildViewById(view2, R.id.notifications_switch);
                                                                if (switchMaterial3 != null) {
                                                                    i = R.id.realtime_switch;
                                                                    SwitchMaterial switchMaterial4 = (SwitchMaterial) ViewBindings.findChildViewById(view2, R.id.realtime_switch);
                                                                    if (switchMaterial4 != null) {
                                                                        i = R.id.retry_button;
                                                                        MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(view2, R.id.retry_button);
                                                                        if (materialButton != null) {
                                                                            return new ActivityAnalyticsBinding(drawerLayout, drawerLayout, navigationView, swipeRefreshLayout, searchView, tabLayout, toolbar, viewPager2, switchMaterial, switchMaterial2, autoCompleteTextView, linearLayout, linearLayout2, floatingActionButton, autoCompleteTextView2, progressBar, switchMaterial3, switchMaterial4, materialButton);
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
