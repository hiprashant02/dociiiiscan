package com.google.android.gms.internal.ads;

import android.view.View;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzedn implements zzgaz {
    public final /* synthetic */ zzedq zza;
    public final /* synthetic */ View zzb;
    public final /* synthetic */ zzfau zzc;

    public /* synthetic */ zzedn(zzedq zzedqVar, View view, zzfau zzfauVar) {
        this.zza = zzedqVar;
        this.zzb = view;
        this.zzc = zzfauVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgaz
    public final com.google.common.util.concurrent.f zza(Object obj) {
        return zzedq.zzc(this.zza, this.zzb, this.zzc, obj);
    }
}
