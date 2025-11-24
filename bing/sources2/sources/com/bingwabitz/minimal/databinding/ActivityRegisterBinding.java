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

public final class ActivityRegisterBinding implements ViewBinding {
    public final MaterialButton accountTypeButton;
    public final TextInputEditText confirmPasswordEditText;
    public final TextInputLayout confirmPasswordInputLayout;
    public final ImageView confirmPasswordToggleImageView;
    public final TextInputEditText emailEditText;
    public final TextInputLayout emailInputLayout;
    public final TextInputEditText firstNameEditText;
    public final TextInputLayout firstNameInputLayout;
    public final TextInputEditText lastNameEditText;
    public final TextInputLayout lastNameInputLayout;
    public final MaterialButton loginButton;
    public final ShapeableImageView logoImageView;
    public final MaterialCheckBox newsletterCheckBox;
    public final TextInputEditText passwordEditText;
    public final TextInputLayout passwordInputLayout;
    public final MaterialTextView passwordRequirementsText;
    public final MaterialTextView passwordStrengthIndicator;
    public final ImageView passwordToggleImageView;
    public final MaterialButton registerButton;
    public final MaterialCardView registerFormCard;
    public final ConstraintLayout rootLayout;
    private final ConstraintLayout rootView;
    public final MaterialTextView subtitleTextView;
    public final MaterialCheckBox termsCheckBox;
    public final MaterialTextView welcomeTextView;

    private ActivityRegisterBinding(ConstraintLayout constraintLayout, MaterialButton materialButton, TextInputEditText textInputEditText, TextInputLayout textInputLayout, ImageView imageView, TextInputEditText textInputEditText2, TextInputLayout textInputLayout2, TextInputEditText textInputEditText3, TextInputLayout textInputLayout3, TextInputEditText textInputEditText4, TextInputLayout textInputLayout4, MaterialButton materialButton2, ShapeableImageView shapeableImageView, MaterialCheckBox materialCheckBox, TextInputEditText textInputEditText5, TextInputLayout textInputLayout5, MaterialTextView materialTextView, MaterialTextView materialTextView2, ImageView imageView2, MaterialButton materialButton3, MaterialCardView materialCardView, ConstraintLayout constraintLayout2, MaterialTextView materialTextView3, MaterialCheckBox materialCheckBox2, MaterialTextView materialTextView4) {
        this.rootView = constraintLayout;
        this.accountTypeButton = materialButton;
        this.confirmPasswordEditText = textInputEditText;
        this.confirmPasswordInputLayout = textInputLayout;
        this.confirmPasswordToggleImageView = imageView;
        this.emailEditText = textInputEditText2;
        this.emailInputLayout = textInputLayout2;
        this.firstNameEditText = textInputEditText3;
        this.firstNameInputLayout = textInputLayout3;
        this.lastNameEditText = textInputEditText4;
        this.lastNameInputLayout = textInputLayout4;
        this.loginButton = materialButton2;
        this.logoImageView = shapeableImageView;
        this.newsletterCheckBox = materialCheckBox;
        this.passwordEditText = textInputEditText5;
        this.passwordInputLayout = textInputLayout5;
        this.passwordRequirementsText = materialTextView;
        this.passwordStrengthIndicator = materialTextView2;
        this.passwordToggleImageView = imageView2;
        this.registerButton = materialButton3;
        this.registerFormCard = materialCardView;
        this.rootLayout = constraintLayout2;
        this.subtitleTextView = materialTextView3;
        this.termsCheckBox = materialCheckBox2;
        this.welcomeTextView = materialTextView4;
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityRegisterBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, (ViewGroup) null, false);
    }

    public static ActivityRegisterBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.activity_register, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityRegisterBinding bind(View view) {
        View view2 = view;
        int i = R.id.account_type_button;
        MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(view2, R.id.account_type_button);
        if (materialButton != null) {
            i = R.id.confirm_password_edit_text;
            TextInputEditText textInputEditText = (TextInputEditText) ViewBindings.findChildViewById(view2, R.id.confirm_password_edit_text);
            if (textInputEditText != null) {
                i = R.id.confirm_password_input_layout;
                TextInputLayout textInputLayout = (TextInputLayout) ViewBindings.findChildViewById(view2, R.id.confirm_password_input_layout);
                if (textInputLayout != null) {
                    i = R.id.confirm_password_toggle_image_view;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view2, R.id.confirm_password_toggle_image_view);
                    if (imageView != null) {
                        i = R.id.email_edit_text;
                        TextInputEditText textInputEditText2 = (TextInputEditText) ViewBindings.findChildViewById(view2, R.id.email_edit_text);
                        if (textInputEditText2 != null) {
                            i = R.id.email_input_layout;
                            TextInputLayout textInputLayout2 = (TextInputLayout) ViewBindings.findChildViewById(view2, R.id.email_input_layout);
                            if (textInputLayout2 != null) {
                                i = R.id.first_name_edit_text;
                                TextInputEditText textInputEditText3 = (TextInputEditText) ViewBindings.findChildViewById(view2, R.id.first_name_edit_text);
                                if (textInputEditText3 != null) {
                                    i = R.id.first_name_input_layout;
                                    TextInputLayout textInputLayout3 = (TextInputLayout) ViewBindings.findChildViewById(view2, R.id.first_name_input_layout);
                                    if (textInputLayout3 != null) {
                                        i = R.id.last_name_edit_text;
                                        TextInputEditText textInputEditText4 = (TextInputEditText) ViewBindings.findChildViewById(view2, R.id.last_name_edit_text);
                                        if (textInputEditText4 != null) {
                                            i = R.id.last_name_input_layout;
                                            TextInputLayout textInputLayout4 = (TextInputLayout) ViewBindings.findChildViewById(view2, R.id.last_name_input_layout);
                                            if (textInputLayout4 != null) {
                                                i = R.id.login_button;
                                                MaterialButton materialButton2 = (MaterialButton) ViewBindings.findChildViewById(view2, R.id.login_button);
                                                if (materialButton2 != null) {
                                                    i = R.id.logo_image_view;
                                                    ShapeableImageView shapeableImageView = (ShapeableImageView) ViewBindings.findChildViewById(view2, R.id.logo_image_view);
                                                    if (shapeableImageView != null) {
                                                        i = R.id.newsletter_check_box;
                                                        MaterialCheckBox materialCheckBox = (MaterialCheckBox) ViewBindings.findChildViewById(view2, R.id.newsletter_check_box);
                                                        if (materialCheckBox != null) {
                                                            i = R.id.password_edit_text;
                                                            TextInputEditText textInputEditText5 = (TextInputEditText) ViewBindings.findChildViewById(view2, R.id.password_edit_text);
                                                            if (textInputEditText5 != null) {
                                                                i = R.id.password_input_layout;
                                                                TextInputLayout textInputLayout5 = (TextInputLayout) ViewBindings.findChildViewById(view2, R.id.password_input_layout);
                                                                if (textInputLayout5 != null) {
                                                                    i = R.id.password_requirements_text;
                                                                    MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.password_requirements_text);
                                                                    if (materialTextView != null) {
                                                                        i = R.id.password_strength_indicator;
                                                                        MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.password_strength_indicator);
                                                                        if (materialTextView2 != null) {
                                                                            i = R.id.password_toggle_image_view;
                                                                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view2, R.id.password_toggle_image_view);
                                                                            if (imageView2 != null) {
                                                                                i = R.id.register_button;
                                                                                MaterialButton materialButton3 = (MaterialButton) ViewBindings.findChildViewById(view2, R.id.register_button);
                                                                                if (materialButton3 != null) {
                                                                                    i = R.id.register_form_card;
                                                                                    MaterialCardView materialCardView = (MaterialCardView) ViewBindings.findChildViewById(view2, R.id.register_form_card);
                                                                                    if (materialCardView != null) {
                                                                                        ConstraintLayout constraintLayout = (ConstraintLayout) view2;
                                                                                        i = R.id.subtitle_text_view;
                                                                                        MaterialTextView materialTextView3 = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.subtitle_text_view);
                                                                                        if (materialTextView3 != null) {
                                                                                            i = R.id.terms_check_box;
                                                                                            MaterialCheckBox materialCheckBox2 = (MaterialCheckBox) ViewBindings.findChildViewById(view2, R.id.terms_check_box);
                                                                                            if (materialCheckBox2 != null) {
                                                                                                i = R.id.welcome_text_view;
                                                                                                MaterialTextView materialTextView4 = (MaterialTextView) ViewBindings.findChildViewById(view2, R.id.welcome_text_view);
                                                                                                if (materialTextView4 != null) {
                                                                                                    return new ActivityRegisterBinding(constraintLayout, materialButton, textInputEditText, textInputLayout, imageView, textInputEditText2, textInputLayout2, textInputEditText3, textInputLayout3, textInputEditText4, textInputLayout4, materialButton2, shapeableImageView, materialCheckBox, textInputEditText5, textInputLayout5, materialTextView, materialTextView2, imageView2, materialButton3, materialCardView, constraintLayout, materialTextView3, materialCheckBox2, materialTextView4);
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
