package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzhfc extends zzheu {
    static {
        zzhez.zza(Collections.emptyMap());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzhfc(Map map, zzhfa zzhfaVar) {
        super(map);
    }

    public static zzhfb zzc(int i10) {
        return new zzhfb(i10, null);
    }

    @Override // com.google.android.gms.internal.ads.zzhfn, com.google.android.gms.internal.ads.zzhfm
    /* renamed from: zzd */
    public final Map zzb() {
        LinkedHashMap zzb = zzhev.zzb(zza().size());
        for (Map.Entry entry : zza().entrySet()) {
            zzb.put(entry.getKey(), ((zzhfh) entry.getValue()).zzb());
        }
        return Collections.unmodifiableMap(zzb);
    }
}
