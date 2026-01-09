package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import org.json.JSONException;
import org.json.JSONObject;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzeuo implements zzesv {
    private final JSONObject zza;

    public zzeuo(Context context) {
        this.zza = zzbuu.zzc(context, VersionInfoParcel.forPackage());
    }

    public static /* synthetic */ void zzc(zzeuo zzeuoVar, JSONObject jSONObject) {
        try {
            jSONObject.put("gms_sdk_env", zzeuoVar.zza);
        } catch (JSONException unused) {
            com.google.android.gms.ads.internal.util.zze.zza("Failed putting version constants.");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final int zza() {
        return 46;
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final com.google.common.util.concurrent.f zzb() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzma)).booleanValue()) {
            return zzgbs.zzh(new zzeum());
        }
        return zzgbs.zzh(new zzeun(this));
    }
}
