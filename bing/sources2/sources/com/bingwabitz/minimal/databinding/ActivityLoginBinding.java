package com.bingwabitz.minimal.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.bingwabitz.minimal.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.checkbox.MaterialCheckBox;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.android.material.textview.MaterialTextView;

public final class ActivityLoginBinding implements ViewBinding {
    public final MaterialButton biometricButton;
    public final TextInputEditText emailEditText;
    public final TextInputLayout emailInputLayout;
    public final MaterialButton forgotPasswordButton;
    public final MaterialButton loginButton;
    public final MaterialCardView loginFormCard;
    public final ShapeableImageView logoImageView;
    public final TextInputEditText passwordEditText;
    public final TextInputLayout passwordInputLayout;
    public final MaterialTextView passwordStrengthIndicator;
    public final ImageView passwordToggleImageView;
    public final MaterialButton registerButton;
    public final MaterialCheckBox rememberCheckBox;
    public final ConstraintLayout rootLayout;
    private final ConstraintLayout rootView;
    public final MaterialButton socialLoginButton;
    public final MaterialTextView subtitleTextView;
    public final MaterialTextView welcomeTextView;

    private ActivityLoginBinding(ConstraintLayout constraintLayout, MaterialButton materialButton, TextInputEditText textInputEditText, TextInputLayout textInputLayout, MaterialButton materialButton2, MaterialButton materialButton3, MaterialCardView materialCardView, ShapeableImageView shapeableImageView, TextInputEditText textInputEditText2, TextInputLayout textInputLayout2, MaterialTextView materialTextView, ImageView imageView, MaterialButton materialButton4, MaterialCheckBox materialCheckBox, ConstraintLayout constraintLayout2, MaterialButton materialButton5, MaterialTextView materialTextView2, MaterialTextView materialTextView3) {
        this.rootView = constraintLayout;
        this.biometricButton = materialButton;
        this.emailEditText = textInputEditText;
        this.emailInputLayout = textInputLayout;
        this.forgotPasswordButton = materialButton2;
        this.loginButton = materialButton3;
        this.loginFormCard = materialCardView;
        this.logoImageView = shapeableImageView;
        this.passwordEditText = textInputEditText2;
        this.passwordInputLayout = textInputLayout2;
        this.passwordStrengthIndicator = materialTextView;
        this.passwordToggleImageView = imageView;
        this.registerButton = materialButton4;
        this.rememberCheckBox = materialCheckBox;
        this.rootLayout = constraintLayout2;
        this.socialLoginButton = materialButton5;
        this.subtitleTextView = materialTextView2;
        this.welcomeTextView = materialTextView3;
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityLoginBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, (ViewGroup) null, false);
    }

    public static ActivityLoginBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_login, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityLoginBinding bind(View view) {
        View view2 = view;
        int i = R.id.biometric_button;
        MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(view2, R.id.biometric_button);
        if (materialButton != null) {
            i = R.id.email_edit_text;
            TextInputEditText textInputEditText = (TextInputEditText) ViewBindings.findChildViewById(view2, R.id.email_edit_text);
            if (textInputEditText != null) {
                i = R.id.email_input_layout;
                TextInputLayout textInputLayout = (TextInputLayout) ViewBindings.findChildViewById(view2, R.id.email_input_layout);
                if (textInputLayout != null) {
                    i = R.id.forgot_password_button;
                    MaterialButton materialButton2 = (MaterialButton) ViewBindings.findChildViewById(view2, R.id.forgot_password_button);
                    if (materialButton2 != null) {
                        i = R.id.login_button;
                        MaterialButton materialButton3 = (MaterialButton) ViewBindings.findChildViewById(view2, R.id.login_button);
                        if (materialButton3 != null) {
                            i = R.id.login_form_card;
                            MaterialCardView materialCardView = (MaterialCardView) ViewBindings.findChildViewById(view2, R.id.login_form_card);
                            if (materialCardView != null) {
                                i = R.id.logo_image_view;
                                ShapeableImageView shapeableImageView = (ShapeableImageView) ViewBindings.findChildViewById(view2, R.id.logo_image_view);
                                if (shapeableImageView != null) {
                                    i = R.id.password_edit_text;
                                    TextInputEditText textInputEditText2 = (TextInputEditText) ViewBindings.findChildViewById(view2, R.id.password_edit_text);
                                    if (textInputEditText2 != null) {
                                        i = R.id.password_input_layout;
                                        TextInputLayout textInputLayout2 = (TextInputLayout) ViewBindings.findChildViewById(view2, R.id.password_input_layout);
                                        if (textInputLayout2 != null) {
                                            i = R.id.password_strength_indicator;
                                            MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.password_strength_indicator);
                                            if (materialTextView != null) {
                                                i = R.id.password_toggle_image_view;
                                                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view2, R.id.password_toggle_image_view);
                                                if (imageView != null) {
                                                    i = R.id.register_button;
                                                    MaterialButton materialButton4 = (MaterialButton) ViewBindings.findChildViewById(view2, R.id.register_button);
                                                    if (materialButton4 != null) {
                                                        i = R.id.remember_check_box;
                                                        MaterialCheckBox materialCheckBox = (MaterialCheckBox) ViewBindings.findChildViewById(view2, R.id.remember_check_box);
                                                        if (materialCheckBox != null) {
                                                            ConstraintLayout constraintLayout = (ConstraintLayout) view2;
                                                            i = R.id.social_login_button;
                                                            MaterialButton materialButton5 = (MaterialButton) ViewBindings.findChildViewById(view2, R.id.social_login_button);
                                                            if (materialButton5 != null) {
                                                                i = R.id.subtitle_text_view;
                                                                MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.subtitle_text_view);
                                                                if (materialTextView2 != null) {
                                                                    i = R.id.welcome_text_view;
                                                                    MaterialTextView materialTextView3 = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.welcome_text_view);
                                                                    if (materialTextView3 != null) {
                                                                        return new ActivityLoginBinding(constraintLayout, materialButton, textInputEditText, textInputLayout, materialButton2, materialButton3, materialCardView, shapeableImageView, textInputEditText2, textInputLayout2, materialTextView, imageView, materialButton4, materialCheckBox, constraintLayout, materialButton5, materialTextView2, materialTextView3);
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
