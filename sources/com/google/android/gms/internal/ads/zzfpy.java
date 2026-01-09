package com.google.android.gms.internal.ads;

import java.net.URL;
import java.net.URLConnection;
/* compiled from: com.google.android.gms:play-services-ads-api@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzfpy implements zzfpz {
    public final /* synthetic */ URL zza;

    public /* synthetic */ zzfpy(URL url) {
        this.zza = url;
    }

    @Override // com.google.android.gms.internal.ads.zzfpz
    public final URLConnection zza() {
        return zzfqa.zzp(this.zza);
    }
}
