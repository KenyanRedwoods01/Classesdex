package com.bingwabitz.minimal.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.bingwabitz.minimal.R;

public final class ItemScheduledAutomationBinding implements ViewBinding {
    public final Button buttonScheduledEdit;
    public final Button buttonScheduledPause;
    public final Button buttonScheduledPlay;
    public final Button buttonViewSchedule;
    public final CardView cardViewScheduledAutomation;
    public final ImageView imageViewScheduledIcon;
    private final CardView rootView;
    public final TextView textViewCountdown;
    public final TextView textViewSchedule;
    public final TextView textViewScheduledName;
    public final TextView textViewScheduledStatus;

    private ItemScheduledAutomationBinding(CardView cardView, Button button, Button button2, Button button3, Button button4, CardView cardView2, ImageView imageView, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.rootView = cardView;
        this.buttonScheduledEdit = button;
        this.buttonScheduledPause = button2;
        this.buttonScheduledPlay = button3;
        this.buttonViewSchedule = button4;
        this.cardViewScheduledAutomation = cardView2;
        this.imageViewScheduledIcon = imageView;
        this.textViewCountdown = textView;
        this.textViewSchedule = textView2;
        this.textViewScheduledName = textView3;
        this.textViewScheduledStatus = textView4;
    }

    public CardView getRoot() {
        return this.rootView;
    }

    public static ItemScheduledAutomationBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, (ViewGroup) null, false);
    }

    public static ItemScheduledAutomationBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.item_scheduled_automation, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemScheduledAutomationBinding bind(View view) {
        int i = R.id.buttonScheduledEdit;
        Button button = (Button) ViewBindings.findChildViewById(view, R.id.buttonScheduledEdit);
        if (button != null) {
            i = R.id.buttonScheduledPause;
            Button button2 = (Button) ViewBindings.findChildViewById(view, R.id.buttonScheduledPause);
            if (button2 != null) {
                i = R.id.buttonScheduledPlay;
                Button button3 = (Button) ViewBindings.findChildViewById(view, R.id.buttonScheduledPlay);
                if (button3 != null) {
                    i = R.id.buttonViewSchedule;
                    Button button4 = (Button) ViewBindings.findChildViewById(view, R.id.buttonViewSchedule);
                    if (button4 != null) {
                        CardView cardView = (CardView) view;
                        i = R.id.imageViewScheduledIcon;
                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.imageViewScheduledIcon);
                        if (imageView != null) {
                            i = R.id.textViewCountdown;
                            TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.textViewCountdown);
                            if (textView != null) {
                                i = R.id.textViewSchedule;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.textViewSchedule);
                                if (textView2 != null) {
                                    i = R.id.textViewScheduledName;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R.id.textViewScheduledName);
                                    if (textView3 != null) {
                                        i = R.id.textViewScheduledStatus;
                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R.id.textViewScheduledStatus);
                                        if (textView4 != null) {
                                            return new ItemScheduledAutomationBinding(cardView, button, button2, button3, button4, cardView, imageView, textView, textView2, textView3, textView4);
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
