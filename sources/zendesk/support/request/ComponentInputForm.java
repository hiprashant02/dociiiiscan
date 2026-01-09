package zendesk.support.request;

import android.content.Intent;
import android.net.Uri;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import androidx.core.util.e;
import bj.a;
import bj.g;
import com.google.android.material.textfield.TextInputLayout;
import com.zendesk.sdk.R$id;
import com.zendesk.sdk.R$integer;
import com.zendesk.sdk.R$string;
import java.util.List;
import org.opencv.android.LoaderCallbackInterface;
import zendesk.belvedere.q;
import zendesk.support.request.RequestViewConversationsDisabled;
import zendesk.support.suas.Dispatcher;
import zendesk.support.suas.Listener;
import zendesk.support.suas.State;
import zendesk.support.suas.StateSelector;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class ComponentInputForm implements Listener<InputFormModel>, RequestViewConversationsDisabled.MenuItemsDelegate, q.c {
    private final ActionFactory actionFactory;
    private final AttachmentHelper attachmentHelper;
    private final Dispatcher dispatcher;
    private final EditText emailField;
    private final TextInputLayout emailLayout;
    private final Validator<String> emailValidator;
    private boolean inlineValidation = false;
    private final View logo;
    private final EditText messageField;
    private final TextInputLayout messageLayout;
    private final EditText nameField;
    private final TextInputLayout nameLayout;
    private MenuItem sendButton;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.request.ComponentInputForm$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass1 implements Validator<String> {
        AnonymousClass1() {
        }

        @Override // zendesk.support.request.ComponentInputForm.Validator
        public boolean isValid(String str) {
            return e.f4796j.matcher(str).matches();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.request.ComponentInputForm$2  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass2 implements View.OnClickListener {
        final /* synthetic */ InputFormModel val$inputFormModel;

        AnonymousClass2(InputFormModel inputFormModel) {
            this.val$inputFormModel = inputFormModel;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            view.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(this.val$inputFormModel.getReferrerUrl())));
        }
    }

    /* renamed from: zendesk.support.request.ComponentInputForm$3  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass3 implements Runnable {
        AnonymousClass3() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ComponentInputForm.this.logo.setVisibility(0);
        }
    }

    /* loaded from: classes5.dex */
    private static class EmailFieldFocusListener implements View.OnFocusChangeListener {
        private final ComponentInputForm componentInputForm;
        private final EditText editText;

        private EmailFieldFocusListener(ComponentInputForm componentInputForm, EditText editText) {
            this.componentInputForm = componentInputForm;
            this.editText = editText;
        }

        static void install(ComponentInputForm componentInputForm, EditText editText) {
            editText.setOnFocusChangeListener(new EmailFieldFocusListener(componentInputForm, editText));
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z10) {
            if (!z10 && g.b(this.editText.getText().toString())) {
                this.componentInputForm.updateEmailValidation();
                this.componentInputForm.updateSendButton();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public static class InputFormModel {
        private final boolean hasIdentityEmailAddress;
        private final boolean hasIdentityName;
        private final boolean isLoading;
        private final boolean neverRequestEmail;
        private final String referrerUrl;
        private final boolean showZendeskLogo;

        InputFormModel(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, String str) {
            this.neverRequestEmail = z10;
            this.hasIdentityEmailAddress = z11;
            this.hasIdentityName = z12;
            this.isLoading = z13;
            this.showZendeskLogo = z14;
            this.referrerUrl = str;
        }

        private boolean isEmailFieldEnabled() {
            if (!this.hasIdentityEmailAddress && !this.neverRequestEmail) {
                return true;
            }
            return false;
        }

        private boolean isNameFieldEnabled() {
            return !this.hasIdentityName;
        }

        int getEmailFieldVisibility() {
            if (isEmailFieldEnabled()) {
                return 0;
            }
            return 8;
        }

        int getLogoVisibility() {
            if (isLogoEnabled()) {
                return 0;
            }
            return 8;
        }

        int getMessageFieldVisibility() {
            return 0;
        }

        int getNameFieldVisibility() {
            if (isNameFieldEnabled()) {
                return 0;
            }
            return 8;
        }

        String getReferrerUrl() {
            return this.referrerUrl;
        }

        public boolean isLoading() {
            return this.isLoading;
        }

        boolean isLogoEnabled() {
            return this.showZendeskLogo;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public static class InputFormSelector implements StateSelector<InputFormModel> {
        InputFormSelector() {
        }

        @Override // zendesk.support.suas.StateSelector
        public InputFormModel selectData(State state) {
            StateSettings settings = StateConfig.fromState(state).getSettings();
            return new InputFormModel(settings.isNeverRequestEmailOn(), settings.hasIdentityEmailAddress(), settings.hasIdentityName(), StateProgress.fomState(state).getRunningRequests() > 0, settings.isShowZendeskLogo(), settings.getReferrerUrl());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public interface Validator<T> {
        boolean isValid(T t10);
    }

    ComponentInputForm(View view, EditText editText, TextInputLayout textInputLayout, EditText editText2, TextInputLayout textInputLayout2, Validator<String> validator, EditText editText3, TextInputLayout textInputLayout3, Dispatcher dispatcher, ActionFactory actionFactory, AttachmentHelper attachmentHelper) {
        this.logo = view;
        this.nameField = editText;
        this.emailField = editText2;
        this.messageField = editText3;
        this.nameLayout = textInputLayout;
        this.emailLayout = textInputLayout2;
        this.messageLayout = textInputLayout3;
        this.emailValidator = validator;
        this.dispatcher = dispatcher;
        this.actionFactory = actionFactory;
        this.attachmentHelper = attachmentHelper;
        EditTextTextWatcher.install(this, editText, editText2, editText3);
        EmailFieldFocusListener.install(this, editText2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ComponentInputForm create(View view, Dispatcher dispatcher, ActionFactory actionFactory, AttachmentHelper attachmentHelper) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        TextInputLayout textInputLayout = (TextInputLayout) view.findViewById(R$id.request_name_layout);
        EditText editText = (EditText) view.findViewById(R$id.request_name_field);
        TextInputLayout textInputLayout2 = (TextInputLayout) view.findViewById(R$id.request_email_layout);
        EditText editText2 = (EditText) view.findViewById(R$id.request_email_field);
        TextInputLayout textInputLayout3 = (TextInputLayout) view.findViewById(R$id.request_message_layout);
        return new ComponentInputForm(view.findViewById(R$id.request_zendesk_logo), editText, textInputLayout, editText2, textInputLayout2, anonymousClass1, (EditText) view.findViewById(R$id.request_message_field), textInputLayout3, dispatcher, actionFactory, attachmentHelper);
    }

    private boolean doFieldsContainText() {
        boolean z10;
        boolean z11;
        String obj = this.nameField.getText().toString();
        String obj2 = this.emailField.getText().toString();
        String obj3 = this.messageField.getText().toString();
        if (isNameFieldVisible() && !g.b(obj)) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (isEmailFieldVisible() && !g.b(obj2)) {
            z11 = false;
        } else {
            z11 = true;
        }
        boolean b10 = g.b(obj3);
        if (!z10 || !z11 || !b10) {
            return false;
        }
        return true;
    }

    private boolean isEmailFieldVisible() {
        if (this.emailLayout.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    private boolean isEmailInputValid() {
        boolean isEmailFieldVisible = isEmailFieldVisible();
        String obj = this.emailField.getText().toString();
        if (isEmailFieldVisible && !this.emailValidator.isValid(obj)) {
            return false;
        }
        return true;
    }

    private boolean isNameFieldVisible() {
        if (this.nameLayout.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    private void setSendButtonEnabled(boolean z10) {
        if (this.sendButton != null) {
            int i10 = LoaderCallbackInterface.INIT_FAILED;
            if (!z10) {
                i10 = (this.messageLayout.getContext().getResources().getInteger(R$integer.zs_request_menu_send_btn_alpha_inactive) * LoaderCallbackInterface.INIT_FAILED) / 100;
            }
            this.sendButton.getIcon().setAlpha(i10);
            this.sendButton.setEnabled(z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateEmailValidation() {
        if (isEmailInputValid()) {
            this.emailLayout.setError(null);
            return;
        }
        this.inlineValidation = true;
        this.emailLayout.setError(this.emailField.getContext().getString(R$string.error_msg_invalid_email));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateSendButton() {
        boolean doFieldsContainText;
        if (this.inlineValidation) {
            if (doFieldsContainText() && isEmailInputValid()) {
                doFieldsContainText = true;
            } else {
                doFieldsContainText = false;
            }
        } else {
            doFieldsContainText = doFieldsContainText();
        }
        setSendButtonEnabled(doFieldsContainText);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public StateSelector<InputFormModel> getSelector() {
        return new InputFormSelector();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean hasUnsavedInput() {
        String obj = this.nameField.getText().toString();
        String obj2 = this.emailField.getText().toString();
        String obj3 = this.messageField.getText().toString();
        if (this.nameField.isEnabled() && g.b(obj)) {
            return true;
        }
        if ((this.emailField.isEnabled() && g.b(obj2)) || g.b(obj3) || a.i(this.attachmentHelper.getSelectedAttachments())) {
            return true;
        }
        return false;
    }

    @Override // zendesk.belvedere.q.c
    public void onKeyboardDismissed() {
        if (this.logo.getVisibility() != 8) {
            this.logo.post(new AnonymousClass3());
        }
    }

    @Override // zendesk.belvedere.q.c
    public void onKeyboardVisible() {
        if (this.logo.getVisibility() != 8) {
            this.logo.setVisibility(4);
        }
    }

    @Override // zendesk.support.request.RequestViewConversationsDisabled.MenuItemsDelegate
    public void onMenuItemsClicked(MenuItem menuItem) {
        if (menuItem.getItemId() == R$id.request_conversations_disabled_menu_ic_send) {
            onSendMessageRequested();
        }
    }

    @Override // zendesk.support.request.RequestViewConversationsDisabled.MenuItemsDelegate
    public void onMenuItemsInflated(MenuItem menuItem, MenuItem menuItem2) {
        this.sendButton = menuItem;
        updateSendButton();
    }

    void onSendMessageRequested() {
        if (doFieldsContainText() && isEmailInputValid()) {
            if (isNameFieldVisible() || isEmailFieldVisible()) {
                this.dispatcher.dispatch(this.actionFactory.updateNameEmailAsync(this.nameField.getText().toString(), this.emailField.getText().toString()));
            }
            String obj = this.messageField.getText().toString();
            List<StateRequestAttachment> e10 = a.e(this.attachmentHelper.getSelectedAttachments());
            this.dispatcher.dispatch(this.actionFactory.clearMessages());
            this.dispatcher.dispatch(this.actionFactory.createCommentAsync(obj, e10));
            return;
        }
        updateEmailValidation();
        updateSendButton();
    }

    @Override // zendesk.support.suas.Listener
    public void update(InputFormModel inputFormModel) {
        this.logo.setVisibility(inputFormModel.getLogoVisibility());
        this.nameLayout.setVisibility(inputFormModel.getNameFieldVisibility());
        this.emailLayout.setVisibility(inputFormModel.getEmailFieldVisibility());
        this.messageLayout.setVisibility(inputFormModel.getMessageFieldVisibility());
        this.nameLayout.setEnabled(!inputFormModel.isLoading());
        this.emailLayout.setEnabled(!inputFormModel.isLoading());
        this.messageLayout.setEnabled(!inputFormModel.isLoading());
        if (inputFormModel.isLoading()) {
            setSendButtonEnabled(false);
            return;
        }
        this.logo.setOnClickListener((inputFormModel.isLogoEnabled() && g.b(inputFormModel.getReferrerUrl())) ? new AnonymousClass2(inputFormModel) : null);
        updateSendButton();
    }

    /* loaded from: classes5.dex */
    private static class EditTextTextWatcher implements TextWatcher {
        private final ComponentInputForm componentInputForm;

        private EditTextTextWatcher(ComponentInputForm componentInputForm) {
            this.componentInputForm = componentInputForm;
        }

        static void install(ComponentInputForm componentInputForm, EditText... editTextArr) {
            for (EditText editText : editTextArr) {
                editText.addTextChangedListener(new EditTextTextWatcher(componentInputForm));
            }
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            if (this.componentInputForm.inlineValidation) {
                this.componentInputForm.updateEmailValidation();
            }
            this.componentInputForm.updateSendButton();
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
