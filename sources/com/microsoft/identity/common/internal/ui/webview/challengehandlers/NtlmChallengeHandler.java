package com.microsoft.identity.common.internal.ui.webview.challengehandlers;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import com.microsoft.identity.common.R;
import com.microsoft.identity.common.java.providers.RawAuthorizationResult;
import com.microsoft.identity.common.java.ui.webview.authorization.IAuthorizationCompletionCallback;
import com.microsoft.identity.common.logging.Logger;
/* loaded from: classes4.dex */
public final class NtlmChallengeHandler implements IChallengeHandler<NtlmChallenge, Void> {
    private static final String TAG = "NtlmChallengeHandler";
    private final Activity mActivity;
    private final IAuthorizationCompletionCallback mChallengeCallback;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.internal.ui.webview.challengehandlers.NtlmChallengeHandler$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements DialogInterface.OnCancelListener {
        final /* synthetic */ NtlmChallenge val$ntlmChallenge;

        AnonymousClass1(NtlmChallenge ntlmChallenge) {
            this.val$ntlmChallenge = ntlmChallenge;
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            this.val$ntlmChallenge.getHandler().cancel();
            NtlmChallengeHandler.this.cancelRequest();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.internal.ui.webview.challengehandlers.NtlmChallengeHandler$2  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass2 implements DialogInterface.OnClickListener {
        final /* synthetic */ NtlmChallenge val$ntlmChallenge;

        AnonymousClass2(NtlmChallenge ntlmChallenge) {
            this.val$ntlmChallenge = ntlmChallenge;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            this.val$ntlmChallenge.getHandler().cancel();
            NtlmChallengeHandler.this.cancelRequest();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.internal.ui.webview.challengehandlers.NtlmChallengeHandler$3  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass3 implements DialogInterface.OnClickListener {
        final /* synthetic */ String val$methodTag;
        final /* synthetic */ NtlmChallenge val$ntlmChallenge;
        final /* synthetic */ EditText val$passwordView;
        final /* synthetic */ EditText val$usernameView;

        AnonymousClass3(String str, NtlmChallenge ntlmChallenge, EditText editText, EditText editText2) {
            this.val$methodTag = str;
            this.val$ntlmChallenge = ntlmChallenge;
            this.val$usernameView = editText;
            this.val$passwordView = editText2;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            Logger.info(this.val$methodTag, "Proceeding with user supplied username and password.");
            this.val$ntlmChallenge.getHandler().proceed(this.val$usernameView.getText().toString(), this.val$passwordView.getText().toString());
        }
    }

    public NtlmChallengeHandler(Activity activity, IAuthorizationCompletionCallback iAuthorizationCompletionCallback) {
        this.mActivity = activity;
        this.mChallengeCallback = iAuthorizationCompletionCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelRequest() {
        Logger.info(TAG + ":cancelRequest", "Sending intent to cancel authentication activity");
        this.mChallengeCallback.onChallengeResponseReceived(RawAuthorizationResult.fromResultCode(RawAuthorizationResult.ResultCode.CANCELLED));
    }

    private void showHttpAuthDialog(NtlmChallenge ntlmChallenge) {
        View inflate = LayoutInflater.from(this.mActivity).inflate(this.mActivity.getResources().getLayout(R.layout.http_auth_dialog), (ViewGroup) null);
        new AlertDialog.Builder(this.mActivity).setTitle(this.mActivity.getText(R.string.http_auth_dialog_title).toString()).setView(inflate).setPositiveButton(R.string.http_auth_dialog_login, new AnonymousClass3(TAG + ":showHttpAuthDialog", ntlmChallenge, (EditText) inflate.findViewById(R.id.editUserName), (EditText) inflate.findViewById(R.id.editPassword))).setNegativeButton(R.string.http_auth_dialog_cancel, new AnonymousClass2(ntlmChallenge)).setOnCancelListener(new AnonymousClass1(ntlmChallenge)).create().show();
    }

    @Override // com.microsoft.identity.common.internal.ui.webview.challengehandlers.IChallengeHandler
    public Void processChallenge(NtlmChallenge ntlmChallenge) {
        showHttpAuthDialog(ntlmChallenge);
        return null;
    }
}
