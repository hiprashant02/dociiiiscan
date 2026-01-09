package com.google.android.gms.internal.ads;

import java.util.Map;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzcqi implements zzcqj {
    private final Map zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzcqi(Map map) {
        this.zza = map;
    }

    @Override // com.google.android.gms.internal.ads.zzcqj
    public final zzecf zza(int i10, String str) {
        return (zzecf) this.zza.get(str);
    }
}
