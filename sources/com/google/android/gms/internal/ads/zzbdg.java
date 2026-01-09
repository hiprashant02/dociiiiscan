package com.google.android.gms.internal.ads;

import android.os.Bundle;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
final class zzbdg extends androidx.browser.customtabs.b {
    final /* synthetic */ zzbdh zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzbdg(zzbdh zzbdhVar) {
        this.zza = zzbdhVar;
    }

    @Override // androidx.browser.customtabs.b
    public final void onNavigationEvent(int i10, Bundle bundle) {
        this.zza.zze(i10);
    }
}
