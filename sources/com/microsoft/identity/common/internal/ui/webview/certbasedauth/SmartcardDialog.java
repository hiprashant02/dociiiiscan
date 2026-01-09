package com.microsoft.identity.common.internal.ui.webview.certbasedauth;

import android.app.Activity;
import android.app.Dialog;
/* loaded from: classes4.dex */
public abstract class SmartcardDialog {
    protected final Activity mActivity;
    protected Dialog mDialog = null;

    /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.SmartcardDialog$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass1 implements Runnable {
        AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartcardDialog.this.mDialog.show();
        }
    }

    /* renamed from: com.microsoft.identity.common.internal.ui.webview.certbasedauth.SmartcardDialog$2  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass2 implements Runnable {
        AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartcardDialog.this.mDialog.dismiss();
        }
    }

    public SmartcardDialog(Activity activity) {
        this.mActivity = activity;
    }

    abstract void createDialog();

    public void dismiss() {
        this.mActivity.runOnUiThread(new AnonymousClass2());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void onUnexpectedUnplug();

    public void show() {
        this.mActivity.runOnUiThread(new AnonymousClass1());
    }
}
