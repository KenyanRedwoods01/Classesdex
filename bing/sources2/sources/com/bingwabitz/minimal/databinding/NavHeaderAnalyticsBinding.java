package com.bingwabitz.minimal.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import com.bingwabitz.minimal.R;

public final class NavHeaderAnalyticsBinding implements ViewBinding {
    private final LinearLayout rootView;

    private NavHeaderAnalyticsBinding(LinearLayout linearLayout) {
        this.rootView = linearLayout;
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static NavHeaderAnalyticsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, (ViewGroup) null, false);
    }

    public static NavHeaderAnalyticsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.nav_header_analytics, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static NavHeaderAnalyticsBinding bind(View view) {
        if (view != null) {
            return new NavHeaderAnalyticsBinding((LinearLayout) view);
        }
        throw new NullPointerException("rootView");
    }
}
