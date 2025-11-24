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

public final class FragmentBotsBinding implements ViewBinding {
    public final MaterialCardView actionsCard;
    public final MaterialCardView activeBotsCard;
    public final MaterialTextView activeBotsCount;
    public final MaterialTextView activeRateText;
    public final AppBarLayout appBarLayout;
    public final RecyclerView botsRecyclerView;
    public final MaterialTextView botsSubtitleText;
    public final MaterialTextView botsTitleText;
    public final CollapsingToolbarLayout collapsingToolbar;
    public final FloatingActionButton createBotFab;
    public final MaterialButton createFirstBotButton;
    public final MaterialTextView efficiencyText;
    public final LinearLayout emptyStateLayout;
    public final MaterialButton exportButton;
    public final MaterialButton filterButton;
    public final MaterialButton importButton;
    public final MaterialTextView lastUpdatedText;
    public final LinearLayout loadingStateLayout;
    public final MaterialButton refreshButton;
    private final CoordinatorLayout rootView;
    public final MaterialCardView statsOverviewCard;
    public final SwipeRefreshLayout swipeRefreshLayout;
    public final MaterialTextView tasksCompletedText;
    public final MaterialButton templatesButton;
    public final Toolbar toolbar;
    public final MaterialCardView totalBotsCard;
    public final MaterialTextView totalBotsCount;

    private FragmentBotsBinding(CoordinatorLayout coordinatorLayout, MaterialCardView materialCardView, MaterialCardView materialCardView2, MaterialTextView materialTextView, MaterialTextView materialTextView2, AppBarLayout appBarLayout2, RecyclerView recyclerView, MaterialTextView materialTextView3, MaterialTextView materialTextView4, CollapsingToolbarLayout collapsingToolbarLayout, FloatingActionButton floatingActionButton, MaterialButton materialButton, MaterialTextView materialTextView5, LinearLayout linearLayout, MaterialButton materialButton2, MaterialButton materialButton3, MaterialButton materialButton4, MaterialTextView materialTextView6, LinearLayout linearLayout2, MaterialButton materialButton5, MaterialCardView materialCardView3, SwipeRefreshLayout swipeRefreshLayout2, MaterialTextView materialTextView7, MaterialButton materialButton6, Toolbar toolbar2, MaterialCardView materialCardView4, MaterialTextView materialTextView8) {
        this.rootView = coordinatorLayout;
        this.actionsCard = materialCardView;
        this.activeBotsCard = materialCardView2;
        this.activeBotsCount = materialTextView;
        this.activeRateText = materialTextView2;
        this.appBarLayout = appBarLayout2;
        this.botsRecyclerView = recyclerView;
        this.botsSubtitleText = materialTextView3;
        this.botsTitleText = materialTextView4;
        this.collapsingToolbar = collapsingToolbarLayout;
        this.createBotFab = floatingActionButton;
        this.createFirstBotButton = materialButton;
        this.efficiencyText = materialTextView5;
        this.emptyStateLayout = linearLayout;
        this.exportButton = materialButton2;
        this.filterButton = materialButton3;
        this.importButton = materialButton4;
        this.lastUpdatedText = materialTextView6;
        this.loadingStateLayout = linearLayout2;
        this.refreshButton = materialButton5;
        this.statsOverviewCard = materialCardView3;
        this.swipeRefreshLayout = swipeRefreshLayout2;
        this.tasksCompletedText = materialTextView7;
        this.templatesButton = materialButton6;
        this.toolbar = toolbar2;
        this.totalBotsCard = materialCardView4;
        this.totalBotsCount = materialTextView8;
    }

    public CoordinatorLayout getRoot() {
        return this.rootView;
    }

    public static FragmentBotsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, (ViewGroup) null, false);
    }

    public static FragmentBotsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_bots, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentBotsBinding bind(View view) {
        View view2 = view;
        int i = R.id.actions_card;
        MaterialCardView materialCardView = (MaterialCardView) ViewBindings.findChildViewById(view2, R.id.actions_card);
        if (materialCardView != null) {
            i = R.id.active_bots_card;
            MaterialCardView materialCardView2 = (MaterialCardView) ViewBindings.findChildViewById(view2, R.id.active_bots_card);
            if (materialCardView2 != null) {
                i = R.id.active_bots_count;
                MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.active_bots_count);
                if (materialTextView != null) {
                    i = R.id.active_rate_text;
                    MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.active_rate_text);
                    if (materialTextView2 != null) {
                        i = R.id.app_bar_layout;
                        AppBarLayout appBarLayout2 = (AppBarLayout) ViewBindings.findChildViewById(view2, R.id.app_bar_layout);
                        if (appBarLayout2 != null) {
                            i = R.id.bots_recycler_view;
                            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view2, R.id.bots_recycler_view);
                            if (recyclerView != null) {
                                i = R.id.bots_subtitle_text;
                                MaterialTextView materialTextView3 = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.bots_subtitle_text);
                                if (materialTextView3 != null) {
                                    i = R.id.bots_title_text;
                                    MaterialTextView materialTextView4 = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.bots_title_text);
                                    if (materialTextView4 != null) {
                                        i = R.id.collapsing_toolbar;
                                        CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) ViewBindings.findChildViewById(view2, R.id.collapsing_toolbar);
                                        if (collapsingToolbarLayout != null) {
                                            i = R.id.create_bot_fab;
                                            FloatingActionButton floatingActionButton = (FloatingActionButton) ViewBindings.findChildViewById(view2, R.id.create_bot_fab);
                                            if (floatingActionButton != null) {
                                                i = R.id.create_first_bot_button;
                                                MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(view2, R.id.create_first_bot_button);
                                                if (materialButton != null) {
                                                    i = R.id.efficiency_text;
                                                    MaterialTextView materialTextView5 = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.efficiency_text);
                                                    if (materialTextView5 != null) {
                                                        i = R.id.empty_state_layout;
                                                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view2, R.id.empty_state_layout);
                                                        if (linearLayout != null) {
                                                            i = R.id.export_button;
                                                            MaterialButton materialButton2 = (MaterialButton) ViewBindings.findChildViewById(view2, R.id.export_button);
                                                            if (materialButton2 != null) {
                                                                i = R.id.filter_button;
                                                                MaterialButton materialButton3 = (MaterialButton) ViewBindings.findChildViewById(view2, R.id.filter_button);
                                                                if (materialButton3 != null) {
                                                                    i = R.id.import_button;
                                                                    MaterialButton materialButton4 = (MaterialButton) ViewBindings.findChildViewById(view2, R.id.import_button);
                                                                    if (materialButton4 != null) {
                                                                        i = R.id.last_updated_text;
                                                                        MaterialTextView materialTextView6 = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.last_updated_text);
                                                                        if (materialTextView6 != null) {
                                                                            i = R.id.loading_state_layout;
                                                                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view2, R.id.loading_state_layout);
                                                                            if (linearLayout2 != null) {
                                                                                i = R.id.refresh_button;
                                                                                MaterialButton materialButton5 = (MaterialButton) ViewBindings.findChildViewById(view2, R.id.refresh_button);
                                                                                if (materialButton5 != null) {
                                                                                    i = R.id.stats_overview_card;
                                                                                    MaterialCardView materialCardView3 = (MaterialCardView) ViewBindings.findChildViewById(view2, R.id.stats_overview_card);
                                                                                    if (materialCardView3 != null) {
                                                                                        i = R.id.swipe_refresh_layout;
                                                                                        SwipeRefreshLayout swipeRefreshLayout2 = (SwipeRefreshLayout) ViewBindings.findChildViewById(view2, R.id.swipe_refresh_layout);
                                                                                        if (swipeRefreshLayout2 != null) {
                                                                                            i = R.id.tasks_completed_text;
                                                                                            MaterialTextView materialTextView7 = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.tasks_completed_text);
                                                                                            if (materialTextView7 != null) {
                                                                                                i = R.id.templates_button;
                                                                                                MaterialButton materialButton6 = (MaterialButton) ViewBindings.findChildViewById(view2, R.id.templates_button);
                                                                                                if (materialButton6 != null) {
                                                                                                    i = R.id.toolbar;
                                                                                                    Toolbar toolbar2 = (Toolbar) ViewBindings.findChildViewById(view2, R.id.toolbar);
                                                                                                    if (toolbar2 != null) {
                                                                                                        i = R.id.total_bots_card;
                                                                                                        MaterialCardView materialCardView4 = (MaterialCardView) ViewBindings.findChildViewById(view2, R.id.total_bots_card);
                                                                                                        if (materialCardView4 != null) {
                                                                                                            i = R.id.total_bots_count;
                                                                                                            MaterialTextView materialTextView8 = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.total_bots_count);
                                                                                                            if (materialTextView8 != null) {
                                                                                                                return new FragmentBotsBinding((CoordinatorLayout) view2, materialCardView, materialCardView2, materialTextView, materialTextView2, appBarLayout2, recyclerView, materialTextView3, materialTextView4, collapsingToolbarLayout, floatingActionButton, materialButton, materialTextView5, linearLayout, materialButton2, materialButton3, materialButton4, materialTextView6, linearLayout2, materialButton5, materialCardView3, swipeRefreshLayout2, materialTextView7, materialButton6, toolbar2, materialCardView4, materialTextView8);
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
