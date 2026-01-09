package com.google.android.gms.internal.consent_sdk;

import android.util.Log;
import wb.d;
import wb.e;
/* compiled from: com.google.android.ump:user-messaging-platform@@3.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzbg implements e.a {
    @Override // wb.e.a
    public final void onConsentFormLoadFailure(d dVar) {
        Log.e("UserMessagingPlatform", "Failed to load and cache a form, error=".concat(String.valueOf(dVar.b())));
    }
}
