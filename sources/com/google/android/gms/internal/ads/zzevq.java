package com.google.android.gms.internal.ads;

import android.os.Build;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.util.HashMap;
import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzevq implements Callable {
    @Override // java.util.concurrent.Callable
    public final Object call() {
        String[] split;
        HashMap hashMap = new HashMap();
        String str = (String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzZ);
        if (str != null && !str.isEmpty()) {
            if (Build.VERSION.SDK_INT >= ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzaa)).intValue()) {
                for (String str2 : str.split(SchemaConstants.SEPARATOR_COMMA, -1)) {
                    hashMap.put(str2, com.google.android.gms.ads.internal.util.zzcj.zza(str2));
                }
            }
        }
        return new zzevs(hashMap);
    }
}
