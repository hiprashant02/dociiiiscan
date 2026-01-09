package com.google.android.gms.ads.nonagon.signalgeneration;

import android.net.Uri;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zzah implements Callable {
    public final /* synthetic */ zzau zza;
    public final /* synthetic */ Uri zzb;
    public final /* synthetic */ IObjectWrapper zzc;

    public /* synthetic */ zzah(zzau zzauVar, Uri uri, IObjectWrapper iObjectWrapper) {
        this.zza = zzauVar;
        this.zzb = uri;
        this.zzc = iObjectWrapper;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return zzau.zzn(this.zza, this.zzb, this.zzc);
    }
}
