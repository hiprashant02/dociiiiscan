package com.google.android.gms.ads.internal.util;

import android.net.Uri;
import com.google.android.gms.internal.ads.zzfqf;
import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zzn implements Callable {
    public final /* synthetic */ Uri zza;

    public /* synthetic */ zzn(Uri uri) {
        this.zza = uri;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        zzfqf zzfqfVar = zzs.zza;
        com.google.android.gms.ads.internal.zzv.zzq();
        return zzs.zzQ(this.zza);
    }
}
