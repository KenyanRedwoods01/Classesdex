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

public final class ItemCriticalAutomationBinding implements ViewBinding {
    public final Button buttonCriticalLogs;
    public final Button buttonCriticalPlay;
    public final Button buttonCriticalRestart;
    public final Button buttonCriticalStop;
    public final CardView cardViewCriticalAutomation;
    public final ImageView imageViewCriticalIcon;
    private final CardView rootView;
    public final TextView textViewCriticalError;
    public final TextView textViewCriticalName;
    public final TextView textViewCriticalStatus;
    public final TextView textViewLastError;
    public final View viewAlertIndicator;

    private ItemCriticalAutomationBinding(CardView cardView, Button button, Button button2, Button button3, Button button4, CardView cardView2, ImageView imageView, TextView textView, TextView textView2, TextView textView3, TextView textView4, View view) {
        this.rootView = cardView;
        this.buttonCriticalLogs = button;
        this.buttonCriticalPlay = button2;
        this.buttonCriticalRestart = button3;
        this.buttonCriticalStop = button4;
        this.cardViewCriticalAutomation = cardView2;
        this.imageViewCriticalIcon = imageView;
        this.textViewCriticalError = textView;
        this.textViewCriticalName = textView2;
        this.textViewCriticalStatus = textView3;
        this.textViewLastError = textView4;
        this.viewAlertIndicator = view;
    }

    public CardView getRoot() {
        return this.rootView;
    }

    public static ItemCriticalAutomationBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, (ViewGroup) null, false);
    }

    public static ItemCriticalAutomationBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.item_critical_automation, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemCriticalAutomationBinding bind(View view) {
        int i = R.id.buttonCriticalLogs;
        Button button = (Button) ViewBindings.findChildViewById(view, R.id.buttonCriticalLogs);
        if (button != null) {
            i = R.id.buttonCriticalPlay;
            Button button2 = (Button) ViewBindings.findChildViewById(view, R.id.buttonCriticalPlay);
            if (button2 != null) {
                i = R.id.buttonCriticalRestart;
                Button button3 = (Button) ViewBindings.findChildViewById(view, R.id.buttonCriticalRestart);
                if (button3 != null) {
                    i = R.id.buttonCriticalStop;
                    Button button4 = (Button) ViewBindings.findChildViewById(view, R.id.buttonCriticalStop);
                    if (button4 != null) {
                        CardView cardView = (CardView) view;
                        i = R.id.imageViewCriticalIcon;
                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.imageViewCriticalIcon);
                        if (imageView != null) {
                            i = R.id.textViewCriticalError;
                            TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.textViewCriticalError);
                            if (textView != null) {
                                i = R.id.textViewCriticalName;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.textViewCriticalName);
                                if (textView2 != null) {
                                    i = R.id.textViewCriticalStatus;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R.id.textViewCriticalStatus);
                                    if (textView3 != null) {
                                        i = R.id.textViewLastError;
                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R.id.textViewLastError);
                                        if (textView4 != null) {
                                            i = R.id.viewAlertIndicator;
                                            View findChildViewById = ViewBindings.findChildViewById(view, R.id.viewAlertIndicator);
                                            if (findChildViewById != null) {
                                                return new ItemCriticalAutomationBinding(cardView, button, button2, button3, button4, cardView, imageView, textView, textView2, textView3, textView4, findChildViewById);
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
