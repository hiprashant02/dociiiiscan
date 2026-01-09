package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.view.InputEvent;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzclr implements zzgaz {
    public final /* synthetic */ zzclx zza;
    public final /* synthetic */ Uri.Builder zzb;
    public final /* synthetic */ String zzc;
    public final /* synthetic */ InputEvent zzd;

    public /* synthetic */ zzclr(zzclx zzclxVar, Uri.Builder builder, String str, InputEvent inputEvent) {
        this.zza = zzclxVar;
        this.zzb = builder;
        this.zzc = str;
        this.zzd = inputEvent;
    }

    @Override // com.google.android.gms.internal.ads.zzgaz
    public final com.google.common.util.concurrent.f zza(Object obj) {
        return zzclx.zzb(this.zza, this.zzb, this.zzc, this.zzd, (Integer) obj);
    }
}
