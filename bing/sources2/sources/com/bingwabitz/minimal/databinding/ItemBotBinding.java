package com.bingwabitz.minimal.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Switch;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.bingwabitz.minimal.R;

public final class ItemBotBinding implements ViewBinding {
    private final CardView rootView;
    public final Switch switchBotActive;
    public final TextView textBotDescription;
    public final TextView textBotLastRun;
    public final TextView textBotName;
    public final TextView textBotStatus;

    private ItemBotBinding(CardView cardView, Switch switchR, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.rootView = cardView;
        this.switchBotActive = switchR;
        this.textBotDescription = textView;
        this.textBotLastRun = textView2;
        this.textBotName = textView3;
        this.textBotStatus = textView4;
    }

    public CardView getRoot() {
        return this.rootView;
    }

    public static ItemBotBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, (ViewGroup) null, false);
    }

    public static ItemBotBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.item_bot, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemBotBinding bind(View view) {
        int i = R.id.switch_bot_active;
        Switch switchR = (Switch) ViewBindings.findChildViewById(view, R.id.switch_bot_active);
        if (switchR != null) {
            i = R.id.text_bot_description;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.text_bot_description);
            if (textView != null) {
                i = R.id.text_bot_last_run;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.text_bot_last_run);
                if (textView2 != null) {
                    i = R.id.text_bot_name;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R.id.text_bot_name);
                    if (textView3 != null) {
                        i = R.id.text_bot_status;
                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, R.id.text_bot_status);
                        if (textView4 != null) {
                            return new ItemBotBinding((CardView) view, switchR, textView, textView2, textView3, textView4);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
