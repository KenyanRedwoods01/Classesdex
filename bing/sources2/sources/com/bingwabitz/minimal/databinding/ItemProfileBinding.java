package com.bingwabitz.minimal.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.bingwabitz.minimal.R;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textview.MaterialTextView;

public final class ItemProfileBinding implements ViewBinding {
    public final ImageView arrowImageView;
    public final MaterialTextView descriptionTextView;
    public final ImageView iconImageView;
    private final MaterialCardView rootView;
    public final MaterialTextView titleTextView;

    private ItemProfileBinding(MaterialCardView materialCardView, ImageView imageView, MaterialTextView materialTextView, ImageView imageView2, MaterialTextView materialTextView2) {
        this.rootView = materialCardView;
        this.arrowImageView = imageView;
        this.descriptionTextView = materialTextView;
        this.iconImageView = imageView2;
        this.titleTextView = materialTextView2;
    }

    public MaterialCardView getRoot() {
        return this.rootView;
    }

    public static ItemProfileBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, (ViewGroup) null, false);
    }

    public static ItemProfileBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.item_profile, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemProfileBinding bind(View view) {
        int i = R.id.arrowImageView;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.arrowImageView);
        if (imageView != null) {
            i = R.id.descriptionTextView;
            MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, R.id.descriptionTextView);
            if (materialTextView != null) {
                i = R.id.iconImageView;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R.id.iconImageView);
                if (imageView2 != null) {
                    i = R.id.titleTextView;
                    MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, R.id.titleTextView);
                    if (materialTextView2 != null) {
                        return new ItemProfileBinding((MaterialCardView) view, imageView, materialTextView, imageView2, materialTextView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
