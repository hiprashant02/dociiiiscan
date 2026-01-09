package com.google.android.gms.internal.ads;

import com.ironsource.b9;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.LinkedHashMap;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public class zzhet {
    final LinkedHashMap zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzhet(int i10) {
        this.zza = zzhev.zzb(i10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzhet zza(Object obj, zzhfh zzhfhVar) {
        zzhfg.zza(obj, b9.h.W);
        zzhfg.zza(zzhfhVar, IronSourceConstants.EVENTS_PROVIDER);
        this.zza.put(obj, zzhfhVar);
        return this;
    }
}
