package com.google.android.gms.internal.ads;

import java.util.UUID;
import org.json.JSONObject;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzbom implements zzgaz {
    private final String zza = "google.afma.activeView.handleUpdate";
    private final com.google.common.util.concurrent.f zzb;

    public zzbom(com.google.common.util.concurrent.f fVar, String str, zzbnt zzbntVar, zzbns zzbnsVar) {
        this.zzb = fVar;
    }

    public static /* synthetic */ com.google.common.util.concurrent.f zzb(zzbom zzbomVar, Object obj, zzbnn zzbnnVar) {
        zzbzp zzbzpVar = new zzbzp();
        com.google.android.gms.ads.internal.zzv.zzq();
        String uuid = UUID.randomUUID().toString();
        zzbji.zzo.zzc(uuid, new zzbol(zzbomVar, zzbzpVar));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", uuid);
        jSONObject.put("args", (JSONObject) obj);
        zzbnnVar.zzp(zzbomVar.zza, jSONObject);
        return zzbzpVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgaz
    public final com.google.common.util.concurrent.f zza(Object obj) {
        return zzc(obj);
    }

    public final com.google.common.util.concurrent.f zzc(Object obj) {
        return zzgbs.zzn(this.zzb, new zzbok(this, obj), zzbzk.zzg);
    }
}
