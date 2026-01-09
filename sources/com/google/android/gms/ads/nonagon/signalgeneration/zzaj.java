package com.google.android.gms.ads.nonagon.signalgeneration;

import android.net.Uri;
import com.google.android.gms.internal.ads.zzftl;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zzaj implements zzftl {
    public final /* synthetic */ zzau zza;
    public final /* synthetic */ Uri zzb;

    public /* synthetic */ zzaj(zzau zzauVar, Uri uri) {
        this.zza = zzauVar;
        this.zzb = uri;
    }

    @Override // com.google.android.gms.internal.ads.zzftl
    public final Object apply(Object obj) {
        return zzau.zzd(this.zza, this.zzb, (String) obj);
    }
}
