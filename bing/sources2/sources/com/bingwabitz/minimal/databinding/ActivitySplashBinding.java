package com.bingwabitz.minimal.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.bingwabitz.minimal.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.google.android.material.textview.MaterialTextView;

public final class ActivitySplashBinding implements ViewBinding {
    public final MaterialTextView appNameTextView;
    public final MaterialTextView buildTextView;
    public final FloatingActionButton debugFab;
    public final CircularProgressIndicator loadingIndicator;
    public final MaterialTextView loadingTextView;
    public final ShapeableImageView logoImageView;
    private final ConstraintLayout rootView;
    public final MaterialTextView taglineTextView;
    public final MaterialTextView versionTextView;

    private ActivitySplashBinding(ConstraintLayout constraintLayout, MaterialTextView materialTextView, MaterialTextView materialTextView2, FloatingActionButton floatingActionButton, CircularProgressIndicator circularProgressIndicator, MaterialTextView materialTextView3, ShapeableImageView shapeableImageView, MaterialTextView materialTextView4, MaterialTextView materialTextView5) {
        this.rootView = constraintLayout;
        this.appNameTextView = materialTextView;
        this.buildTextView = materialTextView2;
        this.debugFab = floatingActionButton;
        this.loadingIndicator = circularProgressIndicator;
        this.loadingTextView = materialTextView3;
        this.logoImageView = shapeableImageView;
        this.taglineTextView = materialTextView4;
        this.versionTextView = materialTextView5;
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivitySplashBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, (ViewGroup) null, false);
    }

    public static ActivitySplashBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_splash, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivitySplashBinding bind(View view) {
        int i = R.id.app_name_text_view;
        MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, R.id.app_name_text_view);
        if (materialTextView != null) {
            i = R.id.build_text_view;
            MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, R.id.build_text_view);
            if (materialTextView2 != null) {
                i = R.id.debug_fab;
                FloatingActionButton floatingActionButton = (FloatingActionButton) ViewBindings.findChildViewById(view, R.id.debug_fab);
                if (floatingActionButton != null) {
                    i = R.id.loading_indicator;
                    CircularProgressIndicator circularProgressIndicator = (CircularProgressIndicator) ViewBindings.findChildViewById(view, R.id.loading_indicator);
                    if (circularProgressIndicator != null) {
                        i = R.id.loading_text_view;
                        MaterialTextView materialTextView3 = (MaterialTextView) ViewBindings.findChildViewById(view, R.id.loading_text_view);
                        if (materialTextView3 != null) {
                            i = R.id.logo_image_view;
                            ShapeableImageView shapeableImageView = (ShapeableImageView) ViewBindings.findChildViewById(view, R.id.logo_image_view);
                            if (shapeableImageView != null) {
                                i = R.id.tagline_text_view;
                                MaterialTextView materialTextView4 = (MaterialTextView) ViewBindings.findChildViewById(view, R.id.tagline_text_view);
                                if (materialTextView4 != null) {
                                    i = R.id.version_text_view;
                                    MaterialTextView materialTextView5 = (MaterialTextView) ViewBindings.findChildViewById(view, R.id.version_text_view);
                                    if (materialTextView5 != null) {
                                        return new ActivitySplashBinding((ConstraintLayout) view, materialTextView, materialTextView2, floatingActionButton, circularProgressIndicator, materialTextView3, shapeableImageView, materialTextView4, materialTextView5);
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
