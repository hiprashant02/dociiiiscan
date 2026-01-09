package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONObject;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzdmt {
    private final com.google.android.gms.ads.internal.zza zzb;
    private final Context zzc;
    private final zzdre zzd;
    private final Executor zze;
    private final zzauy zzf;
    private final VersionInfoParcel zzg;
    private final zzeat zzi;
    private final zzfio zzj;
    private final zzebe zzk;
    private final zzfbt zzl;
    private com.google.common.util.concurrent.f zzm;
    private final zzdmg zza = new zzdmg();
    private final zzbjz zzh = new zzbjz();

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzdmt(zzdmq zzdmqVar) {
        this.zzc = zzdmq.zza(zzdmqVar);
        this.zze = zzdmq.zzj(zzdmqVar);
        this.zzf = zzdmq.zzb(zzdmqVar);
        this.zzg = zzdmq.zzd(zzdmqVar);
        this.zzb = zzdmq.zzc(zzdmqVar);
        this.zzi = zzdmq.zzf(zzdmqVar);
        this.zzj = zzdmq.zzi(zzdmqVar);
        this.zzd = zzdmq.zze(zzdmqVar);
        this.zzk = zzdmq.zzg(zzdmqVar);
        this.zzl = zzdmq.zzh(zzdmqVar);
    }

    public static /* synthetic */ zzcel zza(zzdmt zzdmtVar, zzcel zzcelVar) {
        zzcelVar.zzag("/result", zzdmtVar.zzh);
        zzcgd zzN = zzcelVar.zzN();
        com.google.android.gms.ads.internal.zzb zzbVar = new com.google.android.gms.ads.internal.zzb(zzdmtVar.zzc, null, null);
        zzeat zzeatVar = zzdmtVar.zzi;
        zzfio zzfioVar = zzdmtVar.zzj;
        zzdre zzdreVar = zzdmtVar.zzd;
        zzdmg zzdmgVar = zzdmtVar.zza;
        zzN.zzV(null, zzdmgVar, zzdmgVar, zzdmgVar, zzdmgVar, false, null, zzbVar, null, null, zzeatVar, zzfioVar, zzdreVar, null, null, null, null, null, null);
        return zzcelVar;
    }

    public final synchronized com.google.common.util.concurrent.f zzg(String str, JSONObject jSONObject) {
        com.google.common.util.concurrent.f fVar = this.zzm;
        if (fVar == null) {
            return zzgbs.zzh(null);
        }
        return zzgbs.zzn(fVar, new zzdmh(this, str, jSONObject), this.zze);
    }

    public final synchronized void zzh(zzfau zzfauVar, zzfax zzfaxVar, zzclx zzclxVar) {
        com.google.common.util.concurrent.f fVar = this.zzm;
        if (fVar == null) {
            return;
        }
        zzgbs.zzr(fVar, new zzdmn(this, zzfauVar, zzfaxVar, zzclxVar), this.zze);
    }

    public final synchronized void zzi() {
        com.google.common.util.concurrent.f fVar = this.zzm;
        if (fVar == null) {
            return;
        }
        zzgbs.zzr(fVar, new zzdmj(this), this.zze);
        this.zzm = null;
    }

    public final synchronized void zzj(String str, Map map) {
        com.google.common.util.concurrent.f fVar = this.zzm;
        if (fVar == null) {
            return;
        }
        zzgbs.zzr(fVar, new zzdmm(this, "sendMessageToNativeJs", map), this.zze);
    }

    public final synchronized void zzk() {
        zzbbz zzbbzVar = zzbci.zzdX;
        com.google.common.util.concurrent.f zzm = zzgbs.zzm(zzgbs.zzk(new zzceu(this.zzc, this.zzf, this.zzg, this.zzb, this.zzk, this.zzl, this.zzd, (String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbbzVar)), zzbzk.zzf), new zzdmi(this), this.zze);
        this.zzm = zzm;
        zzbzn.zza(zzm, "NativeJavascriptExecutor.initializeEngine");
    }

    public final synchronized void zzl(String str, zzbjj zzbjjVar) {
        com.google.common.util.concurrent.f fVar = this.zzm;
        if (fVar == null) {
            return;
        }
        zzgbs.zzr(fVar, new zzdmk(this, str, zzbjjVar), this.zze);
    }

    public final void zzm(WeakReference weakReference, String str, zzbjj zzbjjVar) {
        zzl(str, new zzdmr(this, weakReference, str, zzbjjVar, null));
    }

    public final synchronized void zzn(String str, zzbjj zzbjjVar) {
        com.google.common.util.concurrent.f fVar = this.zzm;
        if (fVar == null) {
            return;
        }
        zzgbs.zzr(fVar, new zzdml(this, str, zzbjjVar), this.zze);
    }
}
