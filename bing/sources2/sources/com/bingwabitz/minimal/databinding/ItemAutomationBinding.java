package com.bingwabitz.minimal.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.bingwabitz.minimal.R;
import com.google.android.material.card.MaterialCardView;

public final class ItemAutomationBinding implements ViewBinding {
    public final ImageView imageViewDelete;
    public final ImageView imageViewEdit;
    public final ImageView imageViewPause;
    public final ImageView imageViewPlay;
    public final ImageView imageViewStop;
    private final MaterialCardView rootView;
    public final TextView textViewAutomationDescription;
    public final TextView textViewAutomationName;
    public final TextView textViewAutomationStatus;

    private ItemAutomationBinding(MaterialCardView materialCardView, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = materialCardView;
        this.imageViewDelete = imageView;
        this.imageViewEdit = imageView2;
        this.imageViewPause = imageView3;
        this.imageViewPlay = imageView4;
        this.imageViewStop = imageView5;
        this.textViewAutomationDescription = textView;
        this.textViewAutomationName = textView2;
        this.textViewAutomationStatus = textView3;
    }

    public MaterialCardView getRoot() {
        return this.rootView;
    }

    public static ItemAutomationBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, (ViewGroup) null, false);
    }

    public static ItemAutomationBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.item_automation, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemAutomationBinding bind(View view) {
        int i = R.id.imageViewDelete;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.imageViewDelete);
        if (imageView != null) {
            i = R.id.imageViewEdit;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, R.id.imageViewEdit);
            if (imageView2 != null) {
                i = R.id.imageViewPause;
                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, R.id.imageViewPause);
                if (imageView3 != null) {
                    i = R.id.imageViewPlay;
                    ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(view, R.id.imageViewPlay);
                    if (imageView4 != null) {
                        i = R.id.imageViewStop;
                        ImageView imageView5 = (ImageView) ViewBindings.findChildViewById(view, R.id.imageViewStop);
                        if (imageView5 != null) {
                            i = R.id.textViewAutomationDescription;
                            TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.textViewAutomationDescription);
                            if (textView != null) {
                                i = R.id.textViewAutomationName;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.textViewAutomationName);
                                if (textView2 != null) {
                                    i = R.id.textViewAutomationStatus;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R.id.textViewAutomationStatus);
                                    if (textView3 != null) {
                                        return new ItemAutomationBinding((MaterialCardView) view, imageView, imageView2, imageView3, imageView4, imageView5, textView, textView2, textView3);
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
