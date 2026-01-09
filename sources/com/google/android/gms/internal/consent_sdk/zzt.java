package com.google.android.gms.internal.consent_sdk;

import com.google.android.ump.ConsentInformation;
/* compiled from: com.google.android.ump:user-messaging-platform@@3.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzt implements Runnable {
    public final /* synthetic */ ConsentInformation.b zza;

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.onConsentInfoUpdateSuccess();
    }
}
