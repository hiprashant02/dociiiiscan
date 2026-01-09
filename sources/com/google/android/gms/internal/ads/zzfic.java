package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzfic implements Callable {
    public final /* synthetic */ zzfif zza;
    public final /* synthetic */ String zzb;

    public /* synthetic */ zzfic(zzfif zzfifVar, String str) {
        this.zza = zzfifVar;
        this.zzb = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return zzfif.zza(this.zza, this.zzb);
    }
}
