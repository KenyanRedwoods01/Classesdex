package com.bingwabitz.minimal.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.bingwabitz.minimal.R;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.textview.MaterialTextView;

public final class FragmentAnalyticsBinding implements ViewBinding {
    public final MaterialCardView actionsCard;
    public final MaterialCardView activeUsersCard;
    public final MaterialTextView activeUsersText;
    public final RecyclerView analyticsRecyclerView;
    public final MaterialTextView analyticsSubtitleText;
    public final MaterialTextView analyticsTitleText;
    public final AppBarLayout appBarLayout;
    public final MaterialCardView chartsCard;
    public final CollapsingToolbarLayout collapsingToolbar;
    public final FloatingActionButton createDashboardFab;
    public final MaterialButton createFirstDashboardButton;
    public final MaterialButton dailyButton;
    public final LinearLayout emptyStateLayout;
    public final MaterialButton exportButton;
    public final MaterialButton filterButton;
    public final MaterialCardView growthCard;
    public final MaterialTextView growthRateText;
    public final LinearLayout loadingStateLayout;
    public final MaterialButton monthlyButton;
    public final MaterialCardView overviewCard;
    public final MaterialButton refreshButton;
    public final MaterialTextView responseTimeAvgText;
    private final CoordinatorLayout rootView;
    public final MaterialButton settingsButton;
    public final MaterialButton shareButton;
    public final MaterialTextView successRateText;
    public final SwipeRefreshLayout swipeRefreshLayout;
    public final Toolbar toolbar;
    public final MaterialCardView totalViewsCard;
    public final MaterialTextView totalViewsText;
    public final MaterialTextView uptimeText;
    public final MaterialButton weeklyButton;
    public final MaterialButton yearlyButton;

    private FragmentAnalyticsBinding(CoordinatorLayout coordinatorLayout, MaterialCardView materialCardView, MaterialCardView materialCardView2, MaterialTextView materialTextView, RecyclerView recyclerView, MaterialTextView materialTextView2, MaterialTextView materialTextView3, AppBarLayout appBarLayout2, MaterialCardView materialCardView3, CollapsingToolbarLayout collapsingToolbarLayout, FloatingActionButton floatingActionButton, MaterialButton materialButton, MaterialButton materialButton2, LinearLayout linearLayout, MaterialButton materialButton3, MaterialButton materialButton4, MaterialCardView materialCardView4, MaterialTextView materialTextView4, LinearLayout linearLayout2, MaterialButton materialButton5, MaterialCardView materialCardView5, MaterialButton materialButton6, MaterialTextView materialTextView5, MaterialButton materialButton7, MaterialButton materialButton8, MaterialTextView materialTextView6, SwipeRefreshLayout swipeRefreshLayout2, Toolbar toolbar2, MaterialCardView materialCardView6, MaterialTextView materialTextView7, MaterialTextView materialTextView8, MaterialButton materialButton9, MaterialButton materialButton10) {
        this.rootView = coordinatorLayout;
        this.actionsCard = materialCardView;
        this.activeUsersCard = materialCardView2;
        this.activeUsersText = materialTextView;
        this.analyticsRecyclerView = recyclerView;
        this.analyticsSubtitleText = materialTextView2;
        this.analyticsTitleText = materialTextView3;
        this.appBarLayout = appBarLayout2;
        this.chartsCard = materialCardView3;
        this.collapsingToolbar = collapsingToolbarLayout;
        this.createDashboardFab = floatingActionButton;
        this.createFirstDashboardButton = materialButton;
        this.dailyButton = materialButton2;
        this.emptyStateLayout = linearLayout;
        this.exportButton = materialButton3;
        this.filterButton = materialButton4;
        this.growthCard = materialCardView4;
        this.growthRateText = materialTextView4;
        this.loadingStateLayout = linearLayout2;
        this.monthlyButton = materialButton5;
        this.overviewCard = materialCardView5;
        this.refreshButton = materialButton6;
        this.responseTimeAvgText = materialTextView5;
        this.settingsButton = materialButton7;
        this.shareButton = materialButton8;
        this.successRateText = materialTextView6;
        this.swipeRefreshLayout = swipeRefreshLayout2;
        this.toolbar = toolbar2;
        this.totalViewsCard = materialCardView6;
        this.totalViewsText = materialTextView7;
        this.uptimeText = materialTextView8;
        this.weeklyButton = materialButton9;
        this.yearlyButton = materialButton10;
    }

    public CoordinatorLayout getRoot() {
        return this.rootView;
    }

    public static FragmentAnalyticsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, (ViewGroup) null, false);
    }

    public static FragmentAnalyticsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_analytics, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentAnalyticsBinding bind(View view) {
        View view2 = view;
        int i = R.id.actions_card;
        MaterialCardView materialCardView = (MaterialCardView) ViewBindings.findChildViewById(view2, R.id.actions_card);
        if (materialCardView != null) {
            i = R.id.active_users_card;
            MaterialCardView materialCardView2 = (MaterialCardView) ViewBindings.findChildViewById(view2, R.id.active_users_card);
            if (materialCardView2 != null) {
                i = R.id.active_users_text;
                MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.active_users_text);
                if (materialTextView != null) {
                    i = R.id.analytics_recycler_view;
                    RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view2, R.id.analytics_recycler_view);
                    if (recyclerView != null) {
                        i = R.id.analytics_subtitle_text;
                        MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.analytics_subtitle_text);
                        if (materialTextView2 != null) {
                            i = R.id.analytics_title_text;
                            MaterialTextView materialTextView3 = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.analytics_title_text);
                            if (materialTextView3 != null) {
                                i = R.id.app_bar_layout;
                                AppBarLayout appBarLayout2 = (AppBarLayout) ViewBindings.findChildViewById(view2, R.id.app_bar_layout);
                                if (appBarLayout2 != null) {
                                    i = R.id.charts_card;
                                    MaterialCardView materialCardView3 = (MaterialCardView) ViewBindings.findChildViewById(view2, R.id.charts_card);
                                    if (materialCardView3 != null) {
                                        i = R.id.collapsing_toolbar;
                                        CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) ViewBindings.findChildViewById(view2, R.id.collapsing_toolbar);
                                        if (collapsingToolbarLayout != null) {
                                            i = R.id.create_dashboard_fab;
                                            FloatingActionButton floatingActionButton = (FloatingActionButton) ViewBindings.findChildViewById(view2, R.id.create_dashboard_fab);
                                            if (floatingActionButton != null) {
                                                i = R.id.create_first_dashboard_button;
                                                MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(view2, R.id.create_first_dashboard_button);
                                                if (materialButton != null) {
                                                    i = R.id.daily_button;
                                                    MaterialButton materialButton2 = (MaterialButton) ViewBindings.findChildViewById(view2, R.id.daily_button);
                                                    if (materialButton2 != null) {
                                                        i = R.id.empty_state_layout;
                                                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view2, R.id.empty_state_layout);
                                                        if (linearLayout != null) {
                                                            i = R.id.export_button;
                                                            MaterialButton materialButton3 = (MaterialButton) ViewBindings.findChildViewById(view2, R.id.export_button);
                                                            if (materialButton3 != null) {
                                                                i = R.id.filter_button;
                                                                MaterialButton materialButton4 = (MaterialButton) ViewBindings.findChildViewById(view2, R.id.filter_button);
                                                                if (materialButton4 != null) {
                                                                    i = R.id.growth_card;
                                                                    MaterialCardView materialCardView4 = (MaterialCardView) ViewBindings.findChildViewById(view2, R.id.growth_card);
                                                                    if (materialCardView4 != null) {
                                                                        i = R.id.growth_rate_text;
                                                                        MaterialTextView materialTextView4 = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.growth_rate_text);
                                                                        if (materialTextView4 != null) {
                                                                            i = R.id.loading_state_layout;
                                                                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view2, R.id.loading_state_layout);
                                                                            if (linearLayout2 != null) {
                                                                                i = R.id.monthly_button;
                                                                                MaterialButton materialButton5 = (MaterialButton) ViewBindings.findChildViewById(view2, R.id.monthly_button);
                                                                                if (materialButton5 != null) {
                                                                                    i = R.id.overview_card;
                                                                                    MaterialCardView materialCardView5 = (MaterialCardView) ViewBindings.findChildViewById(view2, R.id.overview_card);
                                                                                    if (materialCardView5 != null) {
                                                                                        i = R.id.refresh_button;
                                                                                        MaterialButton materialButton6 = (MaterialButton) ViewBindings.findChildViewById(view2, R.id.refresh_button);
                                                                                        if (materialButton6 != null) {
                                                                                            i = R.id.response_time_avg_text;
                                                                                            MaterialTextView materialTextView5 = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.response_time_avg_text);
                                                                                            if (materialTextView5 != null) {
                                                                                                i = R.id.settings_button;
                                                                                                MaterialButton materialButton7 = (MaterialButton) ViewBindings.findChildViewById(view2, R.id.settings_button);
                                                                                                if (materialButton7 != null) {
                                                                                                    i = R.id.share_button;
                                                                                                    MaterialButton materialButton8 = (MaterialButton) ViewBindings.findChildViewById(view2, R.id.share_button);
                                                                                                    if (materialButton8 != null) {
                                                                                                        i = R.id.success_rate_text;
                                                                                                        MaterialTextView materialTextView6 = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.success_rate_text);
                                                                                                        if (materialTextView6 != null) {
                                                                                                            i = R.id.swipe_refresh_layout;
                                                                                                            SwipeRefreshLayout swipeRefreshLayout2 = (SwipeRefreshLayout) ViewBindings.findChildViewById(view2, R.id.swipe_refresh_layout);
                                                                                                            if (swipeRefreshLayout2 != null) {
                                                                                                                i = R.id.toolbar;
                                                                                                                Toolbar toolbar2 = (Toolbar) ViewBindings.findChildViewById(view2, R.id.toolbar);
                                                                                                                if (toolbar2 != null) {
                                                                                                                    i = R.id.total_views_card;
                                                                                                                    MaterialCardView materialCardView6 = (MaterialCardView) ViewBindings.findChildViewById(view2, R.id.total_views_card);
                                                                                                                    if (materialCardView6 != null) {
                                                                                                                        i = R.id.total_views_text;
                                                                                                                        MaterialTextView materialTextView7 = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.total_views_text);
                                                                                                                        if (materialTextView7 != null) {
                                                                                                                            i = R.id.uptime_text;
                                                                                                                            MaterialTextView materialTextView8 = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.uptime_text);
                                                                                                                            if (materialTextView8 != null) {
                                                                                                                                i = R.id.weekly_button;
                                                                                                                                MaterialButton materialButton9 = (MaterialButton) ViewBindings.findChildViewById(view2, R.id.weekly_button);
                                                                                                                                if (materialButton9 != null) {
                                                                                                                                    i = R.id.yearly_button;
                                                                                                                                    MaterialButton materialButton10 = (MaterialButton) ViewBindings.findChildViewById(view2, R.id.yearly_button);
                                                                                                                                    if (materialButton10 != null) {
                                                                                                                                        return new FragmentAnalyticsBinding((CoordinatorLayout) view2, materialCardView, materialCardView2, materialTextView, recyclerView, materialTextView2, materialTextView3, appBarLayout2, materialCardView3, collapsingToolbarLayout, floatingActionButton, materialButton, materialButton2, linearLayout, materialButton3, materialButton4, materialCardView4, materialTextView4, linearLayout2, materialButton5, materialCardView5, materialButton6, materialTextView5, materialButton7, materialButton8, materialTextView6, swipeRefreshLayout2, toolbar2, materialCardView6, materialTextView7, materialTextView8, materialButton9, materialButton10);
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
