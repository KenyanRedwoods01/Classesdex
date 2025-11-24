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

public final class ItemTemplateAutomationBinding implements ViewBinding {
    public final Button buttonPreviewTemplate;
    public final Button buttonUseTemplate;
    public final CardView cardViewTemplateAutomation;
    public final ImageView imageViewTemplateIcon;
    private final CardView rootView;
    public final TextView textViewTemplateCategory;
    public final TextView textViewTemplateDescription;
    public final TextView textViewTemplateName;

    private ItemTemplateAutomationBinding(CardView cardView, Button button, Button button2, CardView cardView2, ImageView imageView, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = cardView;
        this.buttonPreviewTemplate = button;
        this.buttonUseTemplate = button2;
        this.cardViewTemplateAutomation = cardView2;
        this.imageViewTemplateIcon = imageView;
        this.textViewTemplateCategory = textView;
        this.textViewTemplateDescription = textView2;
        this.textViewTemplateName = textView3;
    }

    public CardView getRoot() {
        return this.rootView;
    }

    public static ItemTemplateAutomationBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, (ViewGroup) null, false);
    }

    public static ItemTemplateAutomationBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.item_template_automation, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemTemplateAutomationBinding bind(View view) {
        int i = R.id.buttonPreviewTemplate;
        Button button = (Button) ViewBindings.findChildViewById(view, R.id.buttonPreviewTemplate);
        if (button != null) {
            i = R.id.buttonUseTemplate;
            Button button2 = (Button) ViewBindings.findChildViewById(view, R.id.buttonUseTemplate);
            if (button2 != null) {
                CardView cardView = (CardView) view;
                i = R.id.imageViewTemplateIcon;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, R.id.imageViewTemplateIcon);
                if (imageView != null) {
                    i = R.id.textViewTemplateCategory;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.textViewTemplateCategory);
                    if (textView != null) {
                        i = R.id.textViewTemplateDescription;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, R.id.textViewTemplateDescription);
                        if (textView2 != null) {
                            i = R.id.textViewTemplateName;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R.id.textViewTemplateName);
                            if (textView3 != null) {
                                return new ItemTemplateAutomationBinding(cardView, button, button2, cardView, imageView, textView, textView2, textView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
