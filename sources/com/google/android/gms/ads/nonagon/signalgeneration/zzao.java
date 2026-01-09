package com.google.android.gms.ads.nonagon.signalgeneration;

import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.List;
import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zzao implements Callable {
    public final /* synthetic */ zzau zza;
    public final /* synthetic */ List zzb;
    public final /* synthetic */ IObjectWrapper zzc;

    public /* synthetic */ zzao(zzau zzauVar, List list, IObjectWrapper iObjectWrapper) {
        this.zza = zzauVar;
        this.zzb = list;
        this.zzc = iObjectWrapper;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return zzau.zzD(this.zza, this.zzb, this.zzc);
    }
}
