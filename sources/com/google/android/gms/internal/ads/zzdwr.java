package com.google.android.gms.internal.ads;

import java.io.StringReader;
import org.json.JSONObject;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdwr implements zzgaz {
    public final /* synthetic */ zzdwu zza;

    public /* synthetic */ zzdwr(zzdwu zzdwuVar) {
        this.zza = zzdwuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgaz
    public final com.google.common.util.concurrent.f zza(Object obj) {
        com.google.common.util.concurrent.f zzh;
        zzh = zzgbs.zzh(new zzfbg(new zzfbd(this.zza.zze), zzfbf.zza(new StringReader(((JSONObject) obj).toString()), null)));
        return zzh;
    }
}
