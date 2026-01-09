package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import org.json.JSONObject;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzeep implements Callable {
    public final /* synthetic */ zzeeu zza;
    public final /* synthetic */ com.google.common.util.concurrent.f zzb;
    public final /* synthetic */ com.google.common.util.concurrent.f zzc;
    public final /* synthetic */ zzfbg zzd;
    public final /* synthetic */ zzfau zze;
    public final /* synthetic */ JSONObject zzf;

    public /* synthetic */ zzeep(zzeeu zzeeuVar, com.google.common.util.concurrent.f fVar, com.google.common.util.concurrent.f fVar2, zzfbg zzfbgVar, zzfau zzfauVar, JSONObject jSONObject) {
        this.zza = zzeeuVar;
        this.zzb = fVar;
        this.zzc = fVar2;
        this.zzd = zzfbgVar;
        this.zze = zzfauVar;
        this.zzf = jSONObject;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return zzeeu.zzc(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf);
    }
}
