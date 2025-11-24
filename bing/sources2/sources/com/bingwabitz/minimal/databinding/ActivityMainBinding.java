package com.bingwabitz.minimal.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.bingwabitz.minimal.R;

public final class ActivityMainBinding implements ViewBinding {
    private final LinearLayout rootView;
    public final TextView welcomeText;

    private ActivityMainBinding(LinearLayout linearLayout, TextView textView) {
        this.rootView = linearLayout;
        this.welcomeText = textView;
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ActivityMainBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, (ViewGroup) null, false);
    }

    public static ActivityMainBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_main, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityMainBinding bind(View view) {
        TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.welcome_text);
        if (textView != null) {
            return new ActivityMainBinding((LinearLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(R.id.welcome_text)));
    }
}
