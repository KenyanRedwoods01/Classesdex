package com.bingwabitz.minimal.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.bingwabitz.minimal.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.textview.MaterialTextView;

public final class FragmentProfileBinding implements ViewBinding {
    public final MaterialButton aboutButton;
    public final MaterialCardView accountActionsCard;
    public final MaterialTextView accountLevelText;
    public final MaterialTextView analyticsViewsText;
    public final MaterialTextView botsCreatedText;
    public final MaterialButton deleteAccountButton;
    public final MaterialButton editProfileButton;
    public final MaterialButton helpButton;
    public final MaterialButton logoutButton;
    public final MaterialTextView memberSinceText;
    public final MaterialButton notificationsButton;
    public final MaterialCardView profileHeaderCard;
    public final RecyclerView profileRecyclerView;
    public final MaterialCardView quickActionsCard;
    private final NestedScrollView rootView;
    public final MaterialButton securityButton;
    public final MaterialTextView servicesConfiguredText;
    public final MaterialButton settingsButton;
    public final MaterialCardView statsCard;
    public final ShapeableImageView userAvatarImage;
    public final MaterialTextView userEmailText;
    public final MaterialTextView userNameText;
    public final MaterialTextView userStatusText;

    private FragmentProfileBinding(NestedScrollView nestedScrollView, MaterialButton materialButton, MaterialCardView materialCardView, MaterialTextView materialTextView, MaterialTextView materialTextView2, MaterialTextView materialTextView3, MaterialButton materialButton2, MaterialButton materialButton3, MaterialButton materialButton4, MaterialButton materialButton5, MaterialTextView materialTextView4, MaterialButton materialButton6, MaterialCardView materialCardView2, RecyclerView recyclerView, MaterialCardView materialCardView3, MaterialButton materialButton7, MaterialTextView materialTextView5, MaterialButton materialButton8, MaterialCardView materialCardView4, ShapeableImageView shapeableImageView, MaterialTextView materialTextView6, MaterialTextView materialTextView7, MaterialTextView materialTextView8) {
        this.rootView = nestedScrollView;
        this.aboutButton = materialButton;
        this.accountActionsCard = materialCardView;
        this.accountLevelText = materialTextView;
        this.analyticsViewsText = materialTextView2;
        this.botsCreatedText = materialTextView3;
        this.deleteAccountButton = materialButton2;
        this.editProfileButton = materialButton3;
        this.helpButton = materialButton4;
        this.logoutButton = materialButton5;
        this.memberSinceText = materialTextView4;
        this.notificationsButton = materialButton6;
        this.profileHeaderCard = materialCardView2;
        this.profileRecyclerView = recyclerView;
        this.quickActionsCard = materialCardView3;
        this.securityButton = materialButton7;
        this.servicesConfiguredText = materialTextView5;
        this.settingsButton = materialButton8;
        this.statsCard = materialCardView4;
        this.userAvatarImage = shapeableImageView;
        this.userEmailText = materialTextView6;
        this.userNameText = materialTextView7;
        this.userStatusText = materialTextView8;
    }

    public NestedScrollView getRoot() {
        return this.rootView;
    }

    public static FragmentProfileBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, (ViewGroup) null, false);
    }

    public static FragmentProfileBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_profile, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentProfileBinding bind(View view) {
        View view2 = view;
        int i = R.id.about_button;
        MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(view2, R.id.about_button);
        if (materialButton != null) {
            i = R.id.account_actions_card;
            MaterialCardView materialCardView = (MaterialCardView) ViewBindings.findChildViewById(view2, R.id.account_actions_card);
            if (materialCardView != null) {
                i = R.id.account_level_text;
                MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.account_level_text);
                if (materialTextView != null) {
                    i = R.id.analytics_views_text;
                    MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.analytics_views_text);
                    if (materialTextView2 != null) {
                        i = R.id.bots_created_text;
                        MaterialTextView materialTextView3 = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.bots_created_text);
                        if (materialTextView3 != null) {
                            i = R.id.delete_account_button;
                            MaterialButton materialButton2 = (MaterialButton) ViewBindings.findChildViewById(view2, R.id.delete_account_button);
                            if (materialButton2 != null) {
                                i = R.id.edit_profile_button;
                                MaterialButton materialButton3 = (MaterialButton) ViewBindings.findChildViewById(view2, R.id.edit_profile_button);
                                if (materialButton3 != null) {
                                    i = R.id.help_button;
                                    MaterialButton materialButton4 = (MaterialButton) ViewBindings.findChildViewById(view2, R.id.help_button);
                                    if (materialButton4 != null) {
                                        i = R.id.logout_button;
                                        MaterialButton materialButton5 = (MaterialButton) ViewBindings.findChildViewById(view2, R.id.logout_button);
                                        if (materialButton5 != null) {
                                            i = R.id.member_since_text;
                                            MaterialTextView materialTextView4 = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.member_since_text);
                                            if (materialTextView4 != null) {
                                                i = R.id.notifications_button;
                                                MaterialButton materialButton6 = (MaterialButton) ViewBindings.findChildViewById(view2, R.id.notifications_button);
                                                if (materialButton6 != null) {
                                                    i = R.id.profile_header_card;
                                                    MaterialCardView materialCardView2 = (MaterialCardView) ViewBindings.findChildViewById(view2, R.id.profile_header_card);
                                                    if (materialCardView2 != null) {
                                                        i = R.id.profile_recycler_view;
                                                        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view2, R.id.profile_recycler_view);
                                                        if (recyclerView != null) {
                                                            i = R.id.quick_actions_card;
                                                            MaterialCardView materialCardView3 = (MaterialCardView) ViewBindings.findChildViewById(view2, R.id.quick_actions_card);
                                                            if (materialCardView3 != null) {
                                                                i = R.id.security_button;
                                                                MaterialButton materialButton7 = (MaterialButton) ViewBindings.findChildViewById(view2, R.id.security_button);
                                                                if (materialButton7 != null) {
                                                                    i = R.id.services_configured_text;
                                                                    MaterialTextView materialTextView5 = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.services_configured_text);
                                                                    if (materialTextView5 != null) {
                                                                        i = R.id.settings_button;
                                                                        MaterialButton materialButton8 = (MaterialButton) ViewBindings.findChildViewById(view2, R.id.settings_button);
                                                                        if (materialButton8 != null) {
                                                                            i = R.id.stats_card;
                                                                            MaterialCardView materialCardView4 = (MaterialCardView) ViewBindings.findChildViewById(view2, R.id.stats_card);
                                                                            if (materialCardView4 != null) {
                                                                                i = R.id.user_avatar_image;
                                                                                ShapeableImageView shapeableImageView = (ShapeableImageView) ViewBindings.findChildViewById(view2, R.id.user_avatar_image);
                                                                                if (shapeableImageView != null) {
                                                                                    i = R.id.user_email_text;
                                                                                    MaterialTextView materialTextView6 = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.user_email_text);
                                                                                    if (materialTextView6 != null) {
                                                                                        i = R.id.user_name_text;
                                                                                        MaterialTextView materialTextView7 = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.user_name_text);
                                                                                        if (materialTextView7 != null) {
                                                                                            i = R.id.user_status_text;
                                                                                            MaterialTextView materialTextView8 = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.user_status_text);
                                                                                            if (materialTextView8 != null) {
                                                                                                return new FragmentProfileBinding((NestedScrollView) view2, materialButton, materialCardView, materialTextView, materialTextView2, materialTextView3, materialButton2, materialButton3, materialButton4, materialButton5, materialTextView4, materialButton6, materialCardView2, recyclerView, materialCardView3, materialButton7, materialTextView5, materialButton8, materialCardView4, shapeableImageView, materialTextView6, materialTextView7, materialTextView8);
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
