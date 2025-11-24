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

public final class FragmentServicesBinding implements ViewBinding {
    public final MaterialCardView actionsCard;
    public final MaterialCardView activeServicesCard;
    public final MaterialTextView activeServicesText;
    public final MaterialButton aiCategoryButton;
    public final MaterialButton analyticsButton;
    public final MaterialButton analyticsCategoryButton;
    public final AppBarLayout appBarLayout;
    public final MaterialCardView categoriesCard;
    public final CollapsingToolbarLayout collapsingToolbar;
    public final MaterialButton communicationCategoryButton;
    public final MaterialButton createFirstServiceButton;
    public final FloatingActionButton createServiceFab;
    public final LinearLayout emptyStateLayout;
    public final MaterialTextView errorRateText;
    public final MaterialButton filterButton;
    public final MaterialButton financialCategoryButton;
    public final MaterialButton gridViewButton;
    public final MaterialButton listViewButton;
    public final LinearLayout loadingStateLayout;
    public final MaterialButton marketplaceButton;
    public final MaterialTextView performanceScoreText;
    public final MaterialButton refreshButton;
    public final MaterialTextView responseTimeText;
    private final CoordinatorLayout rootView;
    public final MaterialButton securityCategoryButton;
    public final RecyclerView servicesRecyclerView;
    public final MaterialTextView servicesSubtitleText;
    public final MaterialTextView servicesTitleText;
    public final MaterialButton settingsButton;
    public final MaterialCardView statsCard;
    public final MaterialButton storageCategoryButton;
    public final SwipeRefreshLayout swipeRefreshLayout;
    public final Toolbar toolbar;
    public final MaterialCardView totalServicesCard;
    public final MaterialTextView totalServicesText;
    public final MaterialTextView uptimeText;

    private FragmentServicesBinding(CoordinatorLayout coordinatorLayout, MaterialCardView materialCardView, MaterialCardView materialCardView2, MaterialTextView materialTextView, MaterialButton materialButton, MaterialButton materialButton2, MaterialButton materialButton3, AppBarLayout appBarLayout2, MaterialCardView materialCardView3, CollapsingToolbarLayout collapsingToolbarLayout, MaterialButton materialButton4, MaterialButton materialButton5, FloatingActionButton floatingActionButton, LinearLayout linearLayout, MaterialTextView materialTextView2, MaterialButton materialButton6, MaterialButton materialButton7, MaterialButton materialButton8, MaterialButton materialButton9, LinearLayout linearLayout2, MaterialButton materialButton10, MaterialTextView materialTextView3, MaterialButton materialButton11, MaterialTextView materialTextView4, MaterialButton materialButton12, RecyclerView recyclerView, MaterialTextView materialTextView5, MaterialTextView materialTextView6, MaterialButton materialButton13, MaterialCardView materialCardView4, MaterialButton materialButton14, SwipeRefreshLayout swipeRefreshLayout2, Toolbar toolbar2, MaterialCardView materialCardView5, MaterialTextView materialTextView7, MaterialTextView materialTextView8) {
        this.rootView = coordinatorLayout;
        this.actionsCard = materialCardView;
        this.activeServicesCard = materialCardView2;
        this.activeServicesText = materialTextView;
        this.aiCategoryButton = materialButton;
        this.analyticsButton = materialButton2;
        this.analyticsCategoryButton = materialButton3;
        this.appBarLayout = appBarLayout2;
        this.categoriesCard = materialCardView3;
        this.collapsingToolbar = collapsingToolbarLayout;
        this.communicationCategoryButton = materialButton4;
        this.createFirstServiceButton = materialButton5;
        this.createServiceFab = floatingActionButton;
        this.emptyStateLayout = linearLayout;
        this.errorRateText = materialTextView2;
        this.filterButton = materialButton6;
        this.financialCategoryButton = materialButton7;
        this.gridViewButton = materialButton8;
        this.listViewButton = materialButton9;
        this.loadingStateLayout = linearLayout2;
        this.marketplaceButton = materialButton10;
        this.performanceScoreText = materialTextView3;
        this.refreshButton = materialButton11;
        this.responseTimeText = materialTextView4;
        this.securityCategoryButton = materialButton12;
        this.servicesRecyclerView = recyclerView;
        this.servicesSubtitleText = materialTextView5;
        this.servicesTitleText = materialTextView6;
        this.settingsButton = materialButton13;
        this.statsCard = materialCardView4;
        this.storageCategoryButton = materialButton14;
        this.swipeRefreshLayout = swipeRefreshLayout2;
        this.toolbar = toolbar2;
        this.totalServicesCard = materialCardView5;
        this.totalServicesText = materialTextView7;
        this.uptimeText = materialTextView8;
    }

    public CoordinatorLayout getRoot() {
        return this.rootView;
    }

    public static FragmentServicesBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, (ViewGroup) null, false);
    }

    public static FragmentServicesBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_services, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentServicesBinding bind(View view) {
        View view2 = view;
        int i = R.id.actions_card;
        MaterialCardView materialCardView = (MaterialCardView) ViewBindings.findChildViewById(view2, R.id.actions_card);
        if (materialCardView != null) {
            i = R.id.active_services_card;
            MaterialCardView materialCardView2 = (MaterialCardView) ViewBindings.findChildViewById(view2, R.id.active_services_card);
            if (materialCardView2 != null) {
                i = R.id.active_services_text;
                MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.active_services_text);
                if (materialTextView != null) {
                    i = R.id.ai_category_button;
                    MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(view2, R.id.ai_category_button);
                    if (materialButton != null) {
                        i = R.id.analytics_button;
                        MaterialButton materialButton2 = (MaterialButton) ViewBindings.findChildViewById(view2, R.id.analytics_button);
                        if (materialButton2 != null) {
                            i = R.id.analytics_category_button;
                            MaterialButton materialButton3 = (MaterialButton) ViewBindings.findChildViewById(view2, R.id.analytics_category_button);
                            if (materialButton3 != null) {
                                i = R.id.app_bar_layout;
                                AppBarLayout appBarLayout2 = (AppBarLayout) ViewBindings.findChildViewById(view2, R.id.app_bar_layout);
                                if (appBarLayout2 != null) {
                                    i = R.id.categories_card;
                                    MaterialCardView materialCardView3 = (MaterialCardView) ViewBindings.findChildViewById(view2, R.id.categories_card);
                                    if (materialCardView3 != null) {
                                        i = R.id.collapsing_toolbar;
                                        CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) ViewBindings.findChildViewById(view2, R.id.collapsing_toolbar);
                                        if (collapsingToolbarLayout != null) {
                                            i = R.id.communication_category_button;
                                            MaterialButton materialButton4 = (MaterialButton) ViewBindings.findChildViewById(view2, R.id.communication_category_button);
                                            if (materialButton4 != null) {
                                                i = R.id.create_first_service_button;
                                                MaterialButton materialButton5 = (MaterialButton) ViewBindings.findChildViewById(view2, R.id.create_first_service_button);
                                                if (materialButton5 != null) {
                                                    i = R.id.create_service_fab;
                                                    FloatingActionButton floatingActionButton = (FloatingActionButton) ViewBindings.findChildViewById(view2, R.id.create_service_fab);
                                                    if (floatingActionButton != null) {
                                                        i = R.id.empty_state_layout;
                                                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view2, R.id.empty_state_layout);
                                                        if (linearLayout != null) {
                                                            i = R.id.error_rate_text;
                                                            MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.error_rate_text);
                                                            if (materialTextView2 != null) {
                                                                i = R.id.filter_button;
                                                                MaterialButton materialButton6 = (MaterialButton) ViewBindings.findChildViewById(view2, R.id.filter_button);
                                                                if (materialButton6 != null) {
                                                                    i = R.id.financial_category_button;
                                                                    MaterialButton materialButton7 = (MaterialButton) ViewBindings.findChildViewById(view2, R.id.financial_category_button);
                                                                    if (materialButton7 != null) {
                                                                        i = R.id.grid_view_button;
                                                                        MaterialButton materialButton8 = (MaterialButton) ViewBindings.findChildViewById(view2, R.id.grid_view_button);
                                                                        if (materialButton8 != null) {
                                                                            i = R.id.list_view_button;
                                                                            MaterialButton materialButton9 = (MaterialButton) ViewBindings.findChildViewById(view2, R.id.list_view_button);
                                                                            if (materialButton9 != null) {
                                                                                i = R.id.loading_state_layout;
                                                                                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view2, R.id.loading_state_layout);
                                                                                if (linearLayout2 != null) {
                                                                                    i = R.id.marketplace_button;
                                                                                    MaterialButton materialButton10 = (MaterialButton) ViewBindings.findChildViewById(view2, R.id.marketplace_button);
                                                                                    if (materialButton10 != null) {
                                                                                        i = R.id.performance_score_text;
                                                                                        MaterialTextView materialTextView3 = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.performance_score_text);
                                                                                        if (materialTextView3 != null) {
                                                                                            i = R.id.refresh_button;
                                                                                            MaterialButton materialButton11 = (MaterialButton) ViewBindings.findChildViewById(view2, R.id.refresh_button);
                                                                                            if (materialButton11 != null) {
                                                                                                i = R.id.response_time_text;
                                                                                                MaterialTextView materialTextView4 = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.response_time_text);
                                                                                                if (materialTextView4 != null) {
                                                                                                    i = R.id.security_category_button;
                                                                                                    MaterialButton materialButton12 = (MaterialButton) ViewBindings.findChildViewById(view2, R.id.security_category_button);
                                                                                                    if (materialButton12 != null) {
                                                                                                        i = R.id.services_recycler_view;
                                                                                                        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view2, R.id.services_recycler_view);
                                                                                                        if (recyclerView != null) {
                                                                                                            i = R.id.services_subtitle_text;
                                                                                                            MaterialTextView materialTextView5 = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.services_subtitle_text);
                                                                                                            if (materialTextView5 != null) {
                                                                                                                i = R.id.services_title_text;
                                                                                                                MaterialTextView materialTextView6 = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.services_title_text);
                                                                                                                if (materialTextView6 != null) {
                                                                                                                    i = R.id.settings_button;
                                                                                                                    MaterialButton materialButton13 = (MaterialButton) ViewBindings.findChildViewById(view2, R.id.settings_button);
                                                                                                                    if (materialButton13 != null) {
                                                                                                                        i = R.id.stats_card;
                                                                                                                        MaterialCardView materialCardView4 = (MaterialCardView) ViewBindings.findChildViewById(view2, R.id.stats_card);
                                                                                                                        if (materialCardView4 != null) {
                                                                                                                            i = R.id.storage_category_button;
                                                                                                                            MaterialButton materialButton14 = (MaterialButton) ViewBindings.findChildViewById(view2, R.id.storage_category_button);
                                                                                                                            if (materialButton14 != null) {
                                                                                                                                i = R.id.swipe_refresh_layout;
                                                                                                                                SwipeRefreshLayout swipeRefreshLayout2 = (SwipeRefreshLayout) ViewBindings.findChildViewById(view2, R.id.swipe_refresh_layout);
                                                                                                                                if (swipeRefreshLayout2 != null) {
                                                                                                                                    i = R.id.toolbar;
                                                                                                                                    Toolbar toolbar2 = (Toolbar) ViewBindings.findChildViewById(view2, R.id.toolbar);
                                                                                                                                    if (toolbar2 != null) {
                                                                                                                                        i = R.id.total_services_card;
                                                                                                                                        MaterialCardView materialCardView5 = (MaterialCardView) ViewBindings.findChildViewById(view2, R.id.total_services_card);
                                                                                                                                        if (materialCardView5 != null) {
                                                                                                                                            i = R.id.total_services_text;
                                                                                                                                            MaterialTextView materialTextView7 = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.total_services_text);
                                                                                                                                            if (materialTextView7 != null) {
                                                                                                                                                i = R.id.uptime_text;
                                                                                                                                                MaterialTextView materialTextView8 = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.uptime_text);
                                                                                                                                                if (materialTextView8 != null) {
                                                                                                                                                    return new FragmentServicesBinding((CoordinatorLayout) view2, materialCardView, materialCardView2, materialTextView, materialButton, materialButton2, materialButton3, appBarLayout2, materialCardView3, collapsingToolbarLayout, materialButton4, materialButton5, floatingActionButton, linearLayout, materialTextView2, materialButton6, materialButton7, materialButton8, materialButton9, linearLayout2, materialButton10, materialTextView3, materialButton11, materialTextView4, materialButton12, recyclerView, materialTextView5, materialTextView6, materialButton13, materialCardView4, materialButton14, swipeRefreshLayout2, toolbar2, materialCardView5, materialTextView7, materialTextView8);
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
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
