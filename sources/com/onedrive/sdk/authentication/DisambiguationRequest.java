package com.onedrive.sdk.authentication;

import android.app.Activity;
import com.onedrive.sdk.concurrency.ICallback;
import com.onedrive.sdk.logger.ILogger;
/* loaded from: classes3.dex */
class DisambiguationRequest {
    private final Activity mActivity;
    private final ICallback<DisambiguationResponse> mCallback;
    private final ILogger mLogger;

    /* renamed from: com.onedrive.sdk.authentication.DisambiguationRequest$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    class AnonymousClass1 implements Runnable {
        AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            new DisambiguationDialog(DisambiguationRequest.this.mActivity, DisambiguationRequest.this).show();
        }
    }

    public DisambiguationRequest(Activity activity, ICallback<DisambiguationResponse> iCallback, ILogger iLogger) {
        this.mActivity = activity;
        this.mCallback = iCallback;
        this.mLogger = iLogger;
    }

    public void execute() {
        this.mActivity.runOnUiThread(new AnonymousClass1());
    }

    public ICallback<DisambiguationResponse> getCallback() {
        return this.mCallback;
    }

    public ILogger getLogger() {
        return this.mLogger;
    }
}
