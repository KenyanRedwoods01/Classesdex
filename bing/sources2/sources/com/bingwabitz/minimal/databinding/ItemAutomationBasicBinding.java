package com.bingwabitz.minimal.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.bingwabitz.minimal.R;
import com.google.android.material.chip.Chip;

public final class ItemAutomationBasicBinding implements ViewBinding {
    public final Button buttonFilter;
    public final Button buttonSearch;
    public final Button buttonViewMode;
    public final Chip chipAutomationPriority;
    public final ImageView imageViewAutomationIcon;
    public final ImageView imageViewConfigure;
    public final ImageView imageViewDuplicate;
    public final ImageView imageViewExport;
    public final ImageView imageViewLogs;
    public final ImageView imageViewSchedule;
    public final ImageView imageViewTest;
    public final ProgressBar progressSuccessRate;
    private final CardView rootView;
    public final TextView textViewActiveAutomations;
    public final TextView textViewAutomationName;
    public final TextView textViewAutomationStatus;
    public final TextView textViewAutomationType;
    public final TextView textViewAverageTime;
    public final TextView textViewCriticalErrors;
    public final TextView textViewExecutionTime;
    public final TextView textViewLastRun;
    public final TextView textViewScheduledAutomations;
    public final TextView textViewTotalAutomations;
    public final TextView textViewTotalExecutions;
    public final View viewPerformanceChart;

    private ItemAutomationBasicBinding(CardView cardView, Button button, Button button2, Button button3, Chip chip, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, ImageView imageView7, ProgressBar progressBar, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, View view) {
        this.rootView = cardView;
        this.buttonFilter = button;
        this.buttonSearch = button2;
        this.buttonViewMode = button3;
        this.chipAutomationPriority = chip;
        this.imageViewAutomationIcon = imageView;
        this.imageViewConfigure = imageView2;
        this.imageViewDuplicate = imageView3;
        this.imageViewExport = imageView4;
        this.imageViewLogs = imageView5;
        this.imageViewSchedule = imageView6;
        this.imageViewTest = imageView7;
        this.progressSuccessRate = progressBar;
        this.textViewActiveAutomations = textView;
        this.textViewAutomationName = textView2;
        this.textViewAutomationStatus = textView3;
        this.textViewAutomationType = textView4;
        this.textViewAverageTime = textView5;
        this.textViewCriticalErrors = textView6;
        this.textViewExecutionTime = textView7;
        this.textViewLastRun = textView8;
        this.textViewScheduledAutomations = textView9;
        this.textViewTotalAutomations = textView10;
        this.textViewTotalExecutions = textView11;
        this.viewPerformanceChart = view;
    }

    public CardView getRoot() {
        return this.rootView;
    }

    public static ItemAutomationBasicBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, (ViewGroup) null, false);
    }

    public static ItemAutomationBasicBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.item_automation_basic, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemAutomationBasicBinding bind(View view) {
        View view2 = view;
        int i = R.id.buttonFilter;
        Button button = (Button) ViewBindings.findChildViewById(view2, R.id.buttonFilter);
        if (button != null) {
            i = R.id.buttonSearch;
            Button button2 = (Button) ViewBindings.findChildViewById(view2, R.id.buttonSearch);
            if (button2 != null) {
                i = R.id.buttonViewMode;
                Button button3 = (Button) ViewBindings.findChildViewById(view2, R.id.buttonViewMode);
                if (button3 != null) {
                    i = R.id.chipAutomationPriority;
                    Chip chip = (Chip) ViewBindings.findChildViewById(view2, R.id.chipAutomationPriority);
                    if (chip != null) {
                        i = R.id.imageViewAutomationIcon;
                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view2, R.id.imageViewAutomationIcon);
                        if (imageView != null) {
                            i = R.id.imageViewConfigure;
                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view2, R.id.imageViewConfigure);
                            if (imageView2 != null) {
                                i = R.id.imageViewDuplicate;
                                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view2, R.id.imageViewDuplicate);
                                if (imageView3 != null) {
                                    i = R.id.imageViewExport;
                                    ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(view2, R.id.imageViewExport);
                                    if (imageView4 != null) {
                                        i = R.id.imageViewLogs;
                                        ImageView imageView5 = (ImageView) ViewBindings.findChildViewById(view2, R.id.imageViewLogs);
                                        if (imageView5 != null) {
                                            i = R.id.imageViewSchedule;
                                            ImageView imageView6 = (ImageView) ViewBindings.findChildViewById(view2, R.id.imageViewSchedule);
                                            if (imageView6 != null) {
                                                i = R.id.imageViewTest;
                                                ImageView imageView7 = (ImageView) ViewBindings.findChildViewById(view2, R.id.imageViewTest);
                                                if (imageView7 != null) {
                                                    i = R.id.progressSuccessRate;
                                                    ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view2, R.id.progressSuccessRate);
                                                    if (progressBar != null) {
                                                        i = R.id.textViewActiveAutomations;
                                                        TextView textView = (TextView) ViewBindings.findChildViewById(view2, R.id.textViewActiveAutomations);
                                                        if (textView != null) {
                                                            i = R.id.textViewAutomationName;
                                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view2, R.id.textViewAutomationName);
                                                            if (textView2 != null) {
                                                                i = R.id.textViewAutomationStatus;
                                                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view2, R.id.textViewAutomationStatus);
                                                                if (textView3 != null) {
                                                                    i = R.id.textViewAutomationType;
                                                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view2, R.id.textViewAutomationType);
                                                                    if (textView4 != null) {
                                                                        i = R.id.textViewAverageTime;
                                                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(view2, R.id.textViewAverageTime);
                                                                        if (textView5 != null) {
                                                                            i = R.id.textViewCriticalErrors;
                                                                            TextView textView6 = (TextView) ViewBindings.findChildViewById(view2, R.id.textViewCriticalErrors);
                                                                            if (textView6 != null) {
                                                                                i = R.id.textViewExecutionTime;
                                                                                TextView textView7 = (TextView) ViewBindings.findChildViewById(view2, R.id.textViewExecutionTime);
                                                                                if (textView7 != null) {
                                                                                    i = R.id.textViewLastRun;
                                                                                    TextView textView8 = (TextView) ViewBindings.findChildViewById(view2, R.id.textViewLastRun);
                                                                                    if (textView8 != null) {
                                                                                        i = R.id.textViewScheduledAutomations;
                                                                                        TextView textView9 = (TextView) ViewBindings.findChildViewById(view2, R.id.textViewScheduledAutomations);
                                                                                        if (textView9 != null) {
                                                                                            i = R.id.textViewTotalAutomations;
                                                                                            TextView textView10 = (TextView) ViewBindings.findChildViewById(view2, R.id.textViewTotalAutomations);
                                                                                            if (textView10 != null) {
                                                                                                i = R.id.textViewTotalExecutions;
                                                                                                TextView textView11 = (TextView) ViewBindings.findChildViewById(view2, R.id.textViewTotalExecutions);
                                                                                                if (textView11 != null) {
                                                                                                    i = R.id.viewPerformanceChart;
                                                                                                    View findChildViewById = ViewBindings.findChildViewById(view2, R.id.viewPerformanceChart);
                                                                                                    if (findChildViewById != null) {
                                                                                                        return new ItemAutomationBasicBinding((CardView) view2, button, button2, button3, chip, imageView, imageView2, imageView3, imageView4, imageView5, imageView6, imageView7, progressBar, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11, findChildViewById);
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
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
