package com.bingwabitz.minimal.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.bingwabitz.minimal.R;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.google.android.material.textview.MaterialTextView;
import de.hdodenhof.circleimageview.CircleImageView;

public final class FragmentHomeBinding implements ViewBinding {
    public final MaterialTextView activeBotsCount;
    public final LinearProgressIndicator automationProgress;
    public final MaterialTextView automationStatus;
    public final ImageView automationStatusIcon;
    public final MaterialTextView currentTime;
    public final RecyclerView dashboardRecyclerView;
    public final NestedScrollView nestedScrollView;
    public final LinearLayout noActivityLayout;
    public final MaterialTextView noActivityMessage;
    public final MaterialCardView quickActionAnalytics;
    public final MaterialCardView quickActionBots;
    public final MaterialCardView quickActionHelp;
    public final MaterialCardView quickActionServices;
    public final MaterialCardView quickActionSettings;
    public final FloatingActionButton quickActionsFab;
    public final RecyclerView recentActivityRecycler;
    private final SwipeRefreshLayout rootView;
    public final MaterialTextView runningServicesCount;
    public final MaterialCardView statsActiveBots;
    public final MaterialCardView statsDataUsage;
    public final ImageView statsIconActiveBots;
    public final ImageView statsIconDataUsage;
    public final ImageView statsIconRunningServices;
    public final ImageView statsIconSystemHealth;
    public final ImageView statsIconTodayTasks;
    public final ImageView statsIconUptime;
    public final MaterialCardView statsRunningServices;
    public final MaterialCardView statsSystemHealth;
    public final MaterialTextView statsTitleActiveBots;
    public final MaterialTextView statsTitleDataUsage;
    public final MaterialTextView statsTitleRunningServices;
    public final MaterialTextView statsTitleSystemHealth;
    public final MaterialTextView statsTitleTodayTasks;
    public final MaterialTextView statsTitleUptime;
    public final MaterialCardView statsTodayTasks;
    public final MaterialCardView statsUptime;
    public final MaterialTextView statsValueActiveBots;
    public final MaterialTextView statsValueDataUsage;
    public final MaterialTextView statsValueRunningServices;
    public final MaterialTextView statsValueSystemHealth;
    public final MaterialTextView statsValueTodayTasks;
    public final MaterialTextView statsValueUptime;
    public final SwipeRefreshLayout swipeRefreshLayout;
    public final CircleImageView userAvatar;
    public final MaterialTextView userName;
    public final MaterialCardView welcomeCard;
    public final MaterialTextView welcomeSubtitle;
    public final MaterialTextView welcomeTitle;

    private FragmentHomeBinding(SwipeRefreshLayout swipeRefreshLayout2, MaterialTextView materialTextView, LinearProgressIndicator linearProgressIndicator, MaterialTextView materialTextView2, ImageView imageView, MaterialTextView materialTextView3, RecyclerView recyclerView, NestedScrollView nestedScrollView2, LinearLayout linearLayout, MaterialTextView materialTextView4, MaterialCardView materialCardView, MaterialCardView materialCardView2, MaterialCardView materialCardView3, MaterialCardView materialCardView4, MaterialCardView materialCardView5, FloatingActionButton floatingActionButton, RecyclerView recyclerView2, MaterialTextView materialTextView5, MaterialCardView materialCardView6, MaterialCardView materialCardView7, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, ImageView imageView7, MaterialCardView materialCardView8, MaterialCardView materialCardView9, MaterialTextView materialTextView6, MaterialTextView materialTextView7, MaterialTextView materialTextView8, MaterialTextView materialTextView9, MaterialTextView materialTextView10, MaterialTextView materialTextView11, MaterialCardView materialCardView10, MaterialCardView materialCardView11, MaterialTextView materialTextView12, MaterialTextView materialTextView13, MaterialTextView materialTextView14, MaterialTextView materialTextView15, MaterialTextView materialTextView16, MaterialTextView materialTextView17, SwipeRefreshLayout swipeRefreshLayout3, CircleImageView circleImageView, MaterialTextView materialTextView18, MaterialCardView materialCardView12, MaterialTextView materialTextView19, MaterialTextView materialTextView20) {
        this.rootView = swipeRefreshLayout2;
        this.activeBotsCount = materialTextView;
        this.automationProgress = linearProgressIndicator;
        this.automationStatus = materialTextView2;
        this.automationStatusIcon = imageView;
        this.currentTime = materialTextView3;
        this.dashboardRecyclerView = recyclerView;
        this.nestedScrollView = nestedScrollView2;
        this.noActivityLayout = linearLayout;
        this.noActivityMessage = materialTextView4;
        this.quickActionAnalytics = materialCardView;
        this.quickActionBots = materialCardView2;
        this.quickActionHelp = materialCardView3;
        this.quickActionServices = materialCardView4;
        this.quickActionSettings = materialCardView5;
        this.quickActionsFab = floatingActionButton;
        this.recentActivityRecycler = recyclerView2;
        this.runningServicesCount = materialTextView5;
        this.statsActiveBots = materialCardView6;
        this.statsDataUsage = materialCardView7;
        this.statsIconActiveBots = imageView2;
        this.statsIconDataUsage = imageView3;
        this.statsIconRunningServices = imageView4;
        this.statsIconSystemHealth = imageView5;
        this.statsIconTodayTasks = imageView6;
        this.statsIconUptime = imageView7;
        this.statsRunningServices = materialCardView8;
        this.statsSystemHealth = materialCardView9;
        this.statsTitleActiveBots = materialTextView6;
        this.statsTitleDataUsage = materialTextView7;
        this.statsTitleRunningServices = materialTextView8;
        this.statsTitleSystemHealth = materialTextView9;
        this.statsTitleTodayTasks = materialTextView10;
        this.statsTitleUptime = materialTextView11;
        this.statsTodayTasks = materialCardView10;
        this.statsUptime = materialCardView11;
        this.statsValueActiveBots = materialTextView12;
        this.statsValueDataUsage = materialTextView13;
        this.statsValueRunningServices = materialTextView14;
        this.statsValueSystemHealth = materialTextView15;
        this.statsValueTodayTasks = materialTextView16;
        this.statsValueUptime = materialTextView17;
        this.swipeRefreshLayout = swipeRefreshLayout3;
        this.userAvatar = circleImageView;
        this.userName = materialTextView18;
        this.welcomeCard = materialCardView12;
        this.welcomeSubtitle = materialTextView19;
        this.welcomeTitle = materialTextView20;
    }

    public SwipeRefreshLayout getRoot() {
        return this.rootView;
    }

    public static FragmentHomeBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, (ViewGroup) null, false);
    }

    public static FragmentHomeBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_home, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentHomeBinding bind(View view) {
        View view2 = view;
        int i = R.id.active_bots_count;
        MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.active_bots_count);
        if (materialTextView != null) {
            i = R.id.automation_progress;
            LinearProgressIndicator linearProgressIndicator = (LinearProgressIndicator) ViewBindings.findChildViewById(view2, R.id.automation_progress);
            if (linearProgressIndicator != null) {
                i = R.id.automation_status;
                MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.automation_status);
                if (materialTextView2 != null) {
                    i = R.id.automation_status_icon;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view2, R.id.automation_status_icon);
                    if (imageView != null) {
                        i = R.id.current_time;
                        MaterialTextView materialTextView3 = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.current_time);
                        if (materialTextView3 != null) {
                            i = R.id.dashboard_recycler_view;
                            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view2, R.id.dashboard_recycler_view);
                            if (recyclerView != null) {
                                i = R.id.nested_scroll_view;
                                NestedScrollView nestedScrollView2 = (NestedScrollView) ViewBindings.findChildViewById(view2, R.id.nested_scroll_view);
                                if (nestedScrollView2 != null) {
                                    i = R.id.no_activity_layout;
                                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view2, R.id.no_activity_layout);
                                    if (linearLayout != null) {
                                        i = R.id.no_activity_message;
                                        MaterialTextView materialTextView4 = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.no_activity_message);
                                        if (materialTextView4 != null) {
                                            i = R.id.quick_action_analytics;
                                            MaterialCardView materialCardView = (MaterialCardView) ViewBindings.findChildViewById(view2, R.id.quick_action_analytics);
                                            if (materialCardView != null) {
                                                i = R.id.quick_action_bots;
                                                MaterialCardView materialCardView2 = (MaterialCardView) ViewBindings.findChildViewById(view2, R.id.quick_action_bots);
                                                if (materialCardView2 != null) {
                                                    i = R.id.quick_action_help;
                                                    MaterialCardView materialCardView3 = (MaterialCardView) ViewBindings.findChildViewById(view2, R.id.quick_action_help);
                                                    if (materialCardView3 != null) {
                                                        i = R.id.quick_action_services;
                                                        MaterialCardView materialCardView4 = (MaterialCardView) ViewBindings.findChildViewById(view2, R.id.quick_action_services);
                                                        if (materialCardView4 != null) {
                                                            i = R.id.quick_action_settings;
                                                            MaterialCardView materialCardView5 = (MaterialCardView) ViewBindings.findChildViewById(view2, R.id.quick_action_settings);
                                                            if (materialCardView5 != null) {
                                                                i = R.id.quick_actions_fab;
                                                                FloatingActionButton floatingActionButton = (FloatingActionButton) ViewBindings.findChildViewById(view2, R.id.quick_actions_fab);
                                                                if (floatingActionButton != null) {
                                                                    i = R.id.recent_activity_recycler;
                                                                    RecyclerView recyclerView2 = (RecyclerView) ViewBindings.findChildViewById(view2, R.id.recent_activity_recycler);
                                                                    if (recyclerView2 != null) {
                                                                        i = R.id.running_services_count;
                                                                        MaterialTextView materialTextView5 = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.running_services_count);
                                                                        if (materialTextView5 != null) {
                                                                            i = R.id.stats_active_bots;
                                                                            MaterialCardView materialCardView6 = (MaterialCardView) ViewBindings.findChildViewById(view2, R.id.stats_active_bots);
                                                                            if (materialCardView6 != null) {
                                                                                i = R.id.stats_data_usage;
                                                                                MaterialCardView materialCardView7 = (MaterialCardView) ViewBindings.findChildViewById(view2, R.id.stats_data_usage);
                                                                                if (materialCardView7 != null) {
                                                                                    i = R.id.stats_icon_active_bots;
                                                                                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view2, R.id.stats_icon_active_bots);
                                                                                    if (imageView2 != null) {
                                                                                        i = R.id.stats_icon_data_usage;
                                                                                        ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view2, R.id.stats_icon_data_usage);
                                                                                        if (imageView3 != null) {
                                                                                            i = R.id.stats_icon_running_services;
                                                                                            ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(view2, R.id.stats_icon_running_services);
                                                                                            if (imageView4 != null) {
                                                                                                i = R.id.stats_icon_system_health;
                                                                                                ImageView imageView5 = (ImageView) ViewBindings.findChildViewById(view2, R.id.stats_icon_system_health);
                                                                                                if (imageView5 != null) {
                                                                                                    i = R.id.stats_icon_today_tasks;
                                                                                                    ImageView imageView6 = (ImageView) ViewBindings.findChildViewById(view2, R.id.stats_icon_today_tasks);
                                                                                                    if (imageView6 != null) {
                                                                                                        i = R.id.stats_icon_uptime;
                                                                                                        ImageView imageView7 = (ImageView) ViewBindings.findChildViewById(view2, R.id.stats_icon_uptime);
                                                                                                        if (imageView7 != null) {
                                                                                                            i = R.id.stats_running_services;
                                                                                                            MaterialCardView materialCardView8 = (MaterialCardView) ViewBindings.findChildViewById(view2, R.id.stats_running_services);
                                                                                                            if (materialCardView8 != null) {
                                                                                                                i = R.id.stats_system_health;
                                                                                                                MaterialCardView materialCardView9 = (MaterialCardView) ViewBindings.findChildViewById(view2, R.id.stats_system_health);
                                                                                                                if (materialCardView9 != null) {
                                                                                                                    i = R.id.stats_title_active_bots;
                                                                                                                    MaterialTextView materialTextView6 = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.stats_title_active_bots);
                                                                                                                    if (materialTextView6 != null) {
                                                                                                                        i = R.id.stats_title_data_usage;
                                                                                                                        MaterialTextView materialTextView7 = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.stats_title_data_usage);
                                                                                                                        if (materialTextView7 != null) {
                                                                                                                            i = R.id.stats_title_running_services;
                                                                                                                            MaterialTextView materialTextView8 = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.stats_title_running_services);
                                                                                                                            if (materialTextView8 != null) {
                                                                                                                                i = R.id.stats_title_system_health;
                                                                                                                                MaterialTextView materialTextView9 = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.stats_title_system_health);
                                                                                                                                if (materialTextView9 != null) {
                                                                                                                                    i = R.id.stats_title_today_tasks;
                                                                                                                                    MaterialTextView materialTextView10 = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.stats_title_today_tasks);
                                                                                                                                    if (materialTextView10 != null) {
                                                                                                                                        i = R.id.stats_title_uptime;
                                                                                                                                        MaterialTextView materialTextView11 = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.stats_title_uptime);
                                                                                                                                        if (materialTextView11 != null) {
                                                                                                                                            i = R.id.stats_today_tasks;
                                                                                                                                            MaterialCardView materialCardView10 = (MaterialCardView) ViewBindings.findChildViewById(view2, R.id.stats_today_tasks);
                                                                                                                                            if (materialCardView10 != null) {
                                                                                                                                                i = R.id.stats_uptime;
                                                                                                                                                MaterialCardView materialCardView11 = (MaterialCardView) ViewBindings.findChildViewById(view2, R.id.stats_uptime);
                                                                                                                                                if (materialCardView11 != null) {
                                                                                                                                                    i = R.id.stats_value_active_bots;
                                                                                                                                                    MaterialTextView materialTextView12 = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.stats_value_active_bots);
                                                                                                                                                    if (materialTextView12 != null) {
                                                                                                                                                        i = R.id.stats_value_data_usage;
                                                                                                                                                        MaterialTextView materialTextView13 = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.stats_value_data_usage);
                                                                                                                                                        if (materialTextView13 != null) {
                                                                                                                                                            i = R.id.stats_value_running_services;
                                                                                                                                                            MaterialTextView materialTextView14 = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.stats_value_running_services);
                                                                                                                                                            if (materialTextView14 != null) {
                                                                                                                                                                i = R.id.stats_value_system_health;
                                                                                                                                                                MaterialTextView materialTextView15 = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.stats_value_system_health);
                                                                                                                                                                if (materialTextView15 != null) {
                                                                                                                                                                    i = R.id.stats_value_today_tasks;
                                                                                                                                                                    MaterialTextView materialTextView16 = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.stats_value_today_tasks);
                                                                                                                                                                    if (materialTextView16 != null) {
                                                                                                                                                                        i = R.id.stats_value_uptime;
                                                                                                                                                                        MaterialTextView materialTextView17 = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.stats_value_uptime);
                                                                                                                                                                        if (materialTextView17 != null) {
                                                                                                                                                                            SwipeRefreshLayout swipeRefreshLayout2 = (SwipeRefreshLayout) view2;
                                                                                                                                                                            i = R.id.user_avatar;
                                                                                                                                                                            CircleImageView circleImageView = (CircleImageView) ViewBindings.findChildViewById(view2, R.id.user_avatar);
                                                                                                                                                                            if (circleImageView != null) {
                                                                                                                                                                                i = R.id.user_name;
                                                                                                                                                                                MaterialTextView materialTextView18 = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.user_name);
                                                                                                                                                                                if (materialTextView18 != null) {
                                                                                                                                                                                    i = R.id.welcome_card;
                                                                                                                                                                                    MaterialCardView materialCardView12 = (MaterialCardView) ViewBindings.findChildViewById(view2, R.id.welcome_card);
                                                                                                                                                                                    if (materialCardView12 != null) {
                                                                                                                                                                                        i = R.id.welcome_subtitle;
                                                                                                                                                                                        MaterialTextView materialTextView19 = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.welcome_subtitle);
                                                                                                                                                                                        if (materialTextView19 != null) {
                                                                                                                                                                                            i = R.id.welcome_title;
                                                                                                                                                                                            MaterialTextView materialTextView20 = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.welcome_title);
                                                                                                                                                                                            if (materialTextView20 != null) {
                                                                                                                                                                                                return new FragmentHomeBinding(swipeRefreshLayout2, materialTextView, linearProgressIndicator, materialTextView2, imageView, materialTextView3, recyclerView, nestedScrollView2, linearLayout, materialTextView4, materialCardView, materialCardView2, materialCardView3, materialCardView4, materialCardView5, floatingActionButton, recyclerView2, materialTextView5, materialCardView6, materialCardView7, imageView2, imageView3, imageView4, imageView5, imageView6, imageView7, materialCardView8, materialCardView9, materialTextView6, materialTextView7, materialTextView8, materialTextView9, materialTextView10, materialTextView11, materialCardView10, materialCardView11, materialTextView12, materialTextView13, materialTextView14, materialTextView15, materialTextView16, materialTextView17, swipeRefreshLayout2, circleImageView, materialTextView18, materialCardView12, materialTextView19, materialTextView20);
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
