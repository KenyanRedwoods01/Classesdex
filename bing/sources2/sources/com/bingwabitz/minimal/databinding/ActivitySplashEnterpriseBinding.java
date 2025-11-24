package com.bingwabitz.minimal.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.bingwabitz.minimal.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.progressindicator.LinearProgressIndicator;

public final class ActivitySplashEnterpriseBinding implements ViewBinding {
    public final View accessibilityOverlay;
    public final TextView appNameTextView;
    public final ImageView backgroundAnimationView;
    public final TextView buildTextView;
    public final TextView copyrightTextView;
    public final LinearLayout errorStateContainer;
    public final LinearLayout loadingDotsContainer;
    public final TextView loadingTextView;
    public final ImageView logoImageView;
    public final LinearLayout networkStatusContainer;
    public final ImageView networkStatusIcon;
    public final TextView networkStatusText;
    public final FrameLayout particlesContainer;
    public final LinearLayout performanceContainer;
    public final TextView performanceText;
    public final LinearProgressIndicator progressBar;
    public final MaterialButton retryButton;
    public final RelativeLayout rootLayout;
    private final RelativeLayout rootView;
    public final LinearLayout securityStatusContainer;
    public final ImageView securityStatusIcon;
    public final TextView securityStatusText;
    public final TextView statusTextView;
    public final LinearLayout studioBrandingContainer;
    public final TextView studioBrandingTextView;
    public final TextView taglineTextView;
    public final TextView versionTextView;

    private ActivitySplashEnterpriseBinding(RelativeLayout relativeLayout, View view, TextView textView, ImageView imageView, TextView textView2, TextView textView3, LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView4, ImageView imageView2, LinearLayout linearLayout3, ImageView imageView3, TextView textView5, FrameLayout frameLayout, LinearLayout linearLayout4, TextView textView6, LinearProgressIndicator linearProgressIndicator, MaterialButton materialButton, RelativeLayout relativeLayout2, LinearLayout linearLayout5, ImageView imageView4, TextView textView7, TextView textView8, LinearLayout linearLayout6, TextView textView9, TextView textView10, TextView textView11) {
        this.rootView = relativeLayout;
        this.accessibilityOverlay = view;
        this.appNameTextView = textView;
        this.backgroundAnimationView = imageView;
        this.buildTextView = textView2;
        this.copyrightTextView = textView3;
        this.errorStateContainer = linearLayout;
        this.loadingDotsContainer = linearLayout2;
        this.loadingTextView = textView4;
        this.logoImageView = imageView2;
        this.networkStatusContainer = linearLayout3;
        this.networkStatusIcon = imageView3;
        this.networkStatusText = textView5;
        this.particlesContainer = frameLayout;
        this.performanceContainer = linearLayout4;
        this.performanceText = textView6;
        this.progressBar = linearProgressIndicator;
        this.retryButton = materialButton;
        this.rootLayout = relativeLayout2;
        this.securityStatusContainer = linearLayout5;
        this.securityStatusIcon = imageView4;
        this.securityStatusText = textView7;
        this.statusTextView = textView8;
        this.studioBrandingContainer = linearLayout6;
        this.studioBrandingTextView = textView9;
        this.taglineTextView = textView10;
        this.versionTextView = textView11;
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static ActivitySplashEnterpriseBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, (ViewGroup) null, false);
    }

    public static ActivitySplashEnterpriseBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_splash_enterprise, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivitySplashEnterpriseBinding bind(View view) {
        View view2 = view;
        int i = R.id.accessibilityOverlay;
        View findChildViewById = ViewBindings.findChildViewById(view2, R.id.accessibilityOverlay);
        if (findChildViewById != null) {
            i = R.id.appNameTextView;
            TextView textView = (TextView) ViewBindings.findChildViewById(view2, R.id.appNameTextView);
            if (textView != null) {
                i = R.id.backgroundAnimationView;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view2, R.id.backgroundAnimationView);
                if (imageView != null) {
                    i = R.id.buildTextView;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view2, R.id.buildTextView);
                    if (textView2 != null) {
                        i = R.id.copyrightTextView;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view2, R.id.copyrightTextView);
                        if (textView3 != null) {
                            i = R.id.errorStateContainer;
                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view2, R.id.errorStateContainer);
                            if (linearLayout != null) {
                                i = R.id.loadingDotsContainer;
                                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view2, R.id.loadingDotsContainer);
                                if (linearLayout2 != null) {
                                    i = R.id.loadingTextView;
                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view2, R.id.loadingTextView);
                                    if (textView4 != null) {
                                        i = R.id.logoImageView;
                                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view2, R.id.logoImageView);
                                        if (imageView2 != null) {
                                            i = R.id.networkStatusContainer;
                                            LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view2, R.id.networkStatusContainer);
                                            if (linearLayout3 != null) {
                                                i = R.id.networkStatusIcon;
                                                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view2, R.id.networkStatusIcon);
                                                if (imageView3 != null) {
                                                    i = R.id.networkStatusText;
                                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(view2, R.id.networkStatusText);
                                                    if (textView5 != null) {
                                                        i = R.id.particlesContainer;
                                                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view2, R.id.particlesContainer);
                                                        if (frameLayout != null) {
                                                            i = R.id.performanceContainer;
                                                            LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view2, R.id.performanceContainer);
                                                            if (linearLayout4 != null) {
                                                                i = R.id.performanceText;
                                                                TextView textView6 = (TextView) ViewBindings.findChildViewById(view2, R.id.performanceText);
                                                                if (textView6 != null) {
                                                                    i = R.id.progressBar;
                                                                    LinearProgressIndicator linearProgressIndicator = (LinearProgressIndicator) ViewBindings.findChildViewById(view2, R.id.progressBar);
                                                                    if (linearProgressIndicator != null) {
                                                                        i = R.id.retryButton;
                                                                        MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(view2, R.id.retryButton);
                                                                        if (materialButton != null) {
                                                                            RelativeLayout relativeLayout = (RelativeLayout) view2;
                                                                            i = R.id.securityStatusContainer;
                                                                            LinearLayout linearLayout5 = (LinearLayout) ViewBindings.findChildViewById(view2, R.id.securityStatusContainer);
                                                                            if (linearLayout5 != null) {
                                                                                i = R.id.securityStatusIcon;
                                                                                ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(view2, R.id.securityStatusIcon);
                                                                                if (imageView4 != null) {
                                                                                    i = R.id.securityStatusText;
                                                                                    TextView textView7 = (TextView) ViewBindings.findChildViewById(view2, R.id.securityStatusText);
                                                                                    if (textView7 != null) {
                                                                                        i = R.id.statusTextView;
                                                                                        TextView textView8 = (TextView) ViewBindings.findChildViewById(view2, R.id.statusTextView);
                                                                                        if (textView8 != null) {
                                                                                            i = R.id.studioBrandingContainer;
                                                                                            LinearLayout linearLayout6 = (LinearLayout) ViewBindings.findChildViewById(view2, R.id.studioBrandingContainer);
                                                                                            if (linearLayout6 != null) {
                                                                                                i = R.id.studioBrandingTextView;
                                                                                                TextView textView9 = (TextView) ViewBindings.findChildViewById(view2, R.id.studioBrandingTextView);
                                                                                                if (textView9 != null) {
                                                                                                    i = R.id.taglineTextView;
                                                                                                    TextView textView10 = (TextView) ViewBindings.findChildViewById(view2, R.id.taglineTextView);
                                                                                                    if (textView10 != null) {
                                                                                                        i = R.id.versionTextView;
                                                                                                        TextView textView11 = (TextView) ViewBindings.findChildViewById(view2, R.id.versionTextView);
                                                                                                        if (textView11 != null) {
                                                                                                            return new ActivitySplashEnterpriseBinding(relativeLayout, findChildViewById, textView, imageView, textView2, textView3, linearLayout, linearLayout2, textView4, imageView2, linearLayout3, imageView3, textView5, frameLayout, linearLayout4, textView6, linearProgressIndicator, materialButton, relativeLayout, linearLayout5, imageView4, textView7, textView8, linearLayout6, textView9, textView10, textView11);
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
