package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import org.json.JSONObject;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdkh implements Callable {
    public final /* synthetic */ zzdki zza;
    public final /* synthetic */ com.google.common.util.concurrent.f zzb;
    public final /* synthetic */ com.google.common.util.concurrent.f zzc;
    public final /* synthetic */ com.google.common.util.concurrent.f zzd;
    public final /* synthetic */ com.google.common.util.concurrent.f zze;
    public final /* synthetic */ com.google.common.util.concurrent.f zzf;
    public final /* synthetic */ JSONObject zzg;
    public final /* synthetic */ com.google.common.util.concurrent.f zzh;
    public final /* synthetic */ com.google.common.util.concurrent.f zzi;
    public final /* synthetic */ com.google.common.util.concurrent.f zzj;
    public final /* synthetic */ com.google.common.util.concurrent.f zzk;
    public final /* synthetic */ com.google.common.util.concurrent.f zzl;

    public /* synthetic */ zzdkh(zzdki zzdkiVar, com.google.common.util.concurrent.f fVar, com.google.common.util.concurrent.f fVar2, com.google.common.util.concurrent.f fVar3, com.google.common.util.concurrent.f fVar4, com.google.common.util.concurrent.f fVar5, JSONObject jSONObject, com.google.common.util.concurrent.f fVar6, com.google.common.util.concurrent.f fVar7, com.google.common.util.concurrent.f fVar8, com.google.common.util.concurrent.f fVar9, com.google.common.util.concurrent.f fVar10) {
        this.zza = zzdkiVar;
        this.zzb = fVar;
        this.zzc = fVar2;
        this.zzd = fVar3;
        this.zze = fVar4;
        this.zzf = fVar5;
        this.zzg = jSONObject;
        this.zzh = fVar6;
        this.zzi = fVar7;
        this.zzj = fVar8;
        this.zzk = fVar9;
        this.zzl = fVar10;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return zzdki.zza(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh, this.zzi, this.zzj, this.zzk, this.zzl);
    }
}
