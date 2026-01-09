package com.google.android.gms.internal.ads;

import org.json.JSONException;
import org.json.JSONObject;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzcnf implements zzhey {
    private final zzhfh zza;

    public zzcnf(zzhfh zzhfhVar) {
        this.zza = zzhfhVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhfn, com.google.android.gms.internal.ads.zzhfm
    public final /* bridge */ /* synthetic */ Object zzb() {
        try {
            return new JSONObject(((zzcqx) this.zza).zza().zzz);
        } catch (JSONException unused) {
            return null;
        }
    }
}
