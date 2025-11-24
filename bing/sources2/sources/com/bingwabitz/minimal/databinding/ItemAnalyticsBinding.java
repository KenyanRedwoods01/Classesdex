package com.bingwabitz.minimal.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.bingwabitz.minimal.R;

public final class ItemAnalyticsBinding implements ViewBinding {
    private final CardView rootView;
    public final TextView textAnalyticsName;
    public final TextView textAnalyticsTimestamp;
    public final TextView textAnalyticsValue;

    private ItemAnalyticsBinding(CardView cardView, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = cardView;
        this.textAnalyticsName = textView;
        this.textAnalyticsTimestamp = textView2;
        this.textAnalyticsValue = textView3;
    }

    public CardView getRoot() {
        return this.rootView;
    }

    public static ItemAnalyticsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, (ViewGroup) null, false);
    }

    public static ItemAnalyticsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.item_analytics, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemAnalyticsBinding bind(View view) {
        int i = R.id.text_analytics_name;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.text_analytics_name);
        if (textView != null) {
            i = R.id.text_analytics_timestamp;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.text_analytics_timestamp);
            if (textView2 != null) {
                i = R.id.text_analytics_value;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R.id.text_analytics_value);
                if (textView3 != null) {
                    return new ItemAnalyticsBinding((CardView) view, textView, textView2, textView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
