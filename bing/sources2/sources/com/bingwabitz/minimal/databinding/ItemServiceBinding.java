package com.bingwabitz.minimal.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.bingwabitz.minimal.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.chip.Chip;
import com.google.android.material.progressindicator.CircularProgressIndicator;

public final class ItemServiceBinding implements ViewBinding {
    public final ImageView buttonConfigure;
    public final ImageView buttonDelete;
    public final ImageView buttonLogs;
    public final MaterialButton buttonStart;
    public final MaterialButton buttonStop;
    public final MaterialCardView cardViewService;
    public final Chip chipServicePriority;
    public final ImageView imageViewServiceIcon;
    public final LinearLayout layoutDependencies;
    public final LinearLayout layoutDependencyChips;
    public final LinearLayout layoutErrorAlert;
    public final LinearLayout layoutHealthStatus;
    public final CircularProgressIndicator progressCpu;
    public final CircularProgressIndicator progressDisk;
    public final CircularProgressIndicator progressMemory;
    public final CircularProgressIndicator progressNetwork;
    private final MaterialCardView rootView;
    public final TextView textViewCpuValue;
    public final TextView textViewDiskValue;
    public final TextView textViewErrorCount;
    public final TextView textViewErrorMessage;
    public final TextView textViewHealthStatus;
    public final TextView textViewLastCheck;
    public final TextView textViewMemoryValue;
    public final TextView textViewNetworkValue;
    public final TextView textViewResponseTime;
    public final TextView textViewServiceDescription;
    public final TextView textViewServiceName;
    public final TextView textViewServiceStatus;
    public final TextView textViewSuccessRate;
    public final TextView textViewUptime;
    public final View viewErrorBar;
    public final View viewHealthIndicator;
    public final View viewRipple;
    public final View viewSuccessBar;

    private ItemServiceBinding(MaterialCardView materialCardView, ImageView imageView, ImageView imageView2, ImageView imageView3, MaterialButton materialButton, MaterialButton materialButton2, MaterialCardView materialCardView2, Chip chip, ImageView imageView4, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, CircularProgressIndicator circularProgressIndicator, CircularProgressIndicator circularProgressIndicator2, CircularProgressIndicator circularProgressIndicator3, CircularProgressIndicator circularProgressIndicator4, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, TextView textView13, TextView textView14, View view, View view2, View view3, View view4) {
        this.rootView = materialCardView;
        this.buttonConfigure = imageView;
        this.buttonDelete = imageView2;
        this.buttonLogs = imageView3;
        this.buttonStart = materialButton;
        this.buttonStop = materialButton2;
        this.cardViewService = materialCardView2;
        this.chipServicePriority = chip;
        this.imageViewServiceIcon = imageView4;
        this.layoutDependencies = linearLayout;
        this.layoutDependencyChips = linearLayout2;
        this.layoutErrorAlert = linearLayout3;
        this.layoutHealthStatus = linearLayout4;
        this.progressCpu = circularProgressIndicator;
        this.progressDisk = circularProgressIndicator2;
        this.progressMemory = circularProgressIndicator3;
        this.progressNetwork = circularProgressIndicator4;
        this.textViewCpuValue = textView;
        this.textViewDiskValue = textView2;
        this.textViewErrorCount = textView3;
        this.textViewErrorMessage = textView4;
        this.textViewHealthStatus = textView5;
        this.textViewLastCheck = textView6;
        this.textViewMemoryValue = textView7;
        this.textViewNetworkValue = textView8;
        this.textViewResponseTime = textView9;
        this.textViewServiceDescription = textView10;
        this.textViewServiceName = textView11;
        this.textViewServiceStatus = textView12;
        this.textViewSuccessRate = textView13;
        this.textViewUptime = textView14;
        this.viewErrorBar = view;
        this.viewHealthIndicator = view2;
        this.viewRipple = view3;
        this.viewSuccessBar = view4;
    }

    public MaterialCardView getRoot() {
        return this.rootView;
    }

    public static ItemServiceBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, (ViewGroup) null, false);
    }

    public static ItemServiceBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.item_service, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemServiceBinding bind(View view) {
        View view2 = view;
        int i = R.id.buttonConfigure;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view2, R.id.buttonConfigure);
        if (imageView != null) {
            i = R.id.buttonDelete;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view2, R.id.buttonDelete);
            if (imageView2 != null) {
                i = R.id.buttonLogs;
                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view2, R.id.buttonLogs);
                if (imageView3 != null) {
                    i = R.id.buttonStart;
                    MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(view2, R.id.buttonStart);
                    if (materialButton != null) {
                        i = R.id.buttonStop;
                        MaterialButton materialButton2 = (MaterialButton) ViewBindings.findChildViewById(view2, R.id.buttonStop);
                        if (materialButton2 != null) {
                            MaterialCardView materialCardView = (MaterialCardView) view2;
                            i = R.id.chipServicePriority;
                            Chip chip = (Chip) ViewBindings.findChildViewById(view2, R.id.chipServicePriority);
                            if (chip != null) {
                                i = R.id.imageViewServiceIcon;
                                ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(view2, R.id.imageViewServiceIcon);
                                if (imageView4 != null) {
                                    i = R.id.layoutDependencies;
                                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view2, R.id.layoutDependencies);
                                    if (linearLayout != null) {
                                        i = R.id.layoutDependencyChips;
                                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view2, R.id.layoutDependencyChips);
                                        if (linearLayout2 != null) {
                                            i = R.id.layoutErrorAlert;
                                            LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view2, R.id.layoutErrorAlert);
                                            if (linearLayout3 != null) {
                                                i = R.id.layoutHealthStatus;
                                                LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view2, R.id.layoutHealthStatus);
                                                if (linearLayout4 != null) {
                                                    i = R.id.progressCpu;
                                                    CircularProgressIndicator circularProgressIndicator = (CircularProgressIndicator) ViewBindings.findChildViewById(view2, R.id.progressCpu);
                                                    if (circularProgressIndicator != null) {
                                                        i = R.id.progressDisk;
                                                        CircularProgressIndicator circularProgressIndicator2 = (CircularProgressIndicator) ViewBindings.findChildViewById(view2, R.id.progressDisk);
                                                        if (circularProgressIndicator2 != null) {
                                                            i = R.id.progressMemory;
                                                            CircularProgressIndicator circularProgressIndicator3 = (CircularProgressIndicator) ViewBindings.findChildViewById(view2, R.id.progressMemory);
                                                            if (circularProgressIndicator3 != null) {
                                                                i = R.id.progressNetwork;
                                                                CircularProgressIndicator circularProgressIndicator4 = (CircularProgressIndicator) ViewBindings.findChildViewById(view2, R.id.progressNetwork);
                                                                if (circularProgressIndicator4 != null) {
                                                                    i = R.id.textViewCpuValue;
                                                                    TextView textView = (TextView) ViewBindings.findChildViewById(view2, R.id.textViewCpuValue);
                                                                    if (textView != null) {
                                                                        i = R.id.textViewDiskValue;
                                                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view2, R.id.textViewDiskValue);
                                                                        if (textView2 != null) {
                                                                            i = R.id.textViewErrorCount;
                                                                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view2, R.id.textViewErrorCount);
                                                                            if (textView3 != null) {
                                                                                i = R.id.textViewErrorMessage;
                                                                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view2, R.id.textViewErrorMessage);
                                                                                if (textView4 != null) {
                                                                                    i = R.id.textViewHealthStatus;
                                                                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(view2, R.id.textViewHealthStatus);
                                                                                    if (textView5 != null) {
                                                                                        i = R.id.textViewLastCheck;
                                                                                        TextView textView6 = (TextView) ViewBindings.findChildViewById(view2, R.id.textViewLastCheck);
                                                                                        if (textView6 != null) {
                                                                                            i = R.id.textViewMemoryValue;
                                                                                            TextView textView7 = (TextView) ViewBindings.findChildViewById(view2, R.id.textViewMemoryValue);
                                                                                            if (textView7 != null) {
                                                                                                i = R.id.textViewNetworkValue;
                                                                                                TextView textView8 = (TextView) ViewBindings.findChildViewById(view2, R.id.textViewNetworkValue);
                                                                                                if (textView8 != null) {
                                                                                                    i = R.id.textViewResponseTime;
                                                                                                    TextView textView9 = (TextView) ViewBindings.findChildViewById(view2, R.id.textViewResponseTime);
                                                                                                    if (textView9 != null) {
                                                                                                        i = R.id.textViewServiceDescription;
                                                                                                        TextView textView10 = (TextView) ViewBindings.findChildViewById(view2, R.id.textViewServiceDescription);
                                                                                                        if (textView10 != null) {
                                                                                                            i = R.id.textViewServiceName;
                                                                                                            TextView textView11 = (TextView) ViewBindings.findChildViewById(view2, R.id.textViewServiceName);
                                                                                                            if (textView11 != null) {
                                                                                                                i = R.id.textViewServiceStatus;
                                                                                                                TextView textView12 = (TextView) ViewBindings.findChildViewById(view2, R.id.textViewServiceStatus);
                                                                                                                if (textView12 != null) {
                                                                                                                    i = R.id.textViewSuccessRate;
                                                                                                                    TextView textView13 = (TextView) ViewBindings.findChildViewById(view2, R.id.textViewSuccessRate);
                                                                                                                    if (textView13 != null) {
                                                                                                                        i = R.id.textViewUptime;
                                                                                                                        TextView textView14 = (TextView) ViewBindings.findChildViewById(view2, R.id.textViewUptime);
                                                                                                                        if (textView14 != null) {
                                                                                                                            i = R.id.viewErrorBar;
                                                                                                                            View findChildViewById = ViewBindings.findChildViewById(view2, R.id.viewErrorBar);
                                                                                                                            if (findChildViewById != null) {
                                                                                                                                i = R.id.viewHealthIndicator;
                                                                                                                                View findChildViewById2 = ViewBindings.findChildViewById(view2, R.id.viewHealthIndicator);
                                                                                                                                if (findChildViewById2 != null) {
                                                                                                                                    i = R.id.viewRipple;
                                                                                                                                    View findChildViewById3 = ViewBindings.findChildViewById(view2, R.id.viewRipple);
                                                                                                                                    if (findChildViewById3 != null) {
                                                                                                                                        i = R.id.viewSuccessBar;
                                                                                                                                        View findChildViewById4 = ViewBindings.findChildViewById(view2, R.id.viewSuccessBar);
                                                                                                                                        if (findChildViewById4 != null) {
                                                                                                                                            return new ItemServiceBinding(materialCardView, imageView, imageView2, imageView3, materialButton, materialButton2, materialCardView, chip, imageView4, linearLayout, linearLayout2, linearLayout3, linearLayout4, circularProgressIndicator, circularProgressIndicator2, circularProgressIndicator3, circularProgressIndicator4, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11, textView12, textView13, textView14, findChildViewById, findChildViewById2, findChildViewById3, findChildViewById4);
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
