package com.google.android.gms.internal.ads;

import android.view.View;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzdje {
    private final zzdoe zza;
    private final zzdmt zzb;
    private final zzcne zzc;
    private final zzdhy zzd;

    public zzdje(zzdoe zzdoeVar, zzdmt zzdmtVar, zzcne zzcneVar, zzdhy zzdhyVar) {
        this.zza = zzdoeVar;
        this.zzb = zzdmtVar;
        this.zzc = zzcneVar;
        this.zzd = zzdhyVar;
    }

    public static /* synthetic */ void zzb(zzdje zzdjeVar, zzcel zzcelVar, Map map) {
        int i10 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzi("Hiding native ads overlay.");
        zzcelVar.zzF().setVisibility(8);
        zzdjeVar.zzc.zze(false);
    }

    public static /* synthetic */ void zzd(zzdje zzdjeVar, zzcel zzcelVar, Map map) {
        int i10 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzi("Showing native ads overlay.");
        zzcelVar.zzF().setVisibility(0);
        zzdjeVar.zzc.zze(true);
    }

    public static /* synthetic */ void zze(zzdje zzdjeVar, Map map, boolean z10, int i10, String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put("messageType", "htmlLoaded");
        hashMap.put("id", (String) map.get("id"));
        zzdjeVar.zzb.zzj("sendMessageToNativeJs", hashMap);
    }

    public final View zza() {
        zzcel zza = this.zza.zza(com.google.android.gms.ads.internal.client.zzr.zzc(), null, null);
        zza.zzF().setVisibility(8);
        zza.zzag("/sendMessageToSdk", new zzdiy(this));
        zza.zzag("/adMuted", new zzdiz(this));
        WeakReference weakReference = new WeakReference(zza);
        zzdja zzdjaVar = new zzdja(this);
        zzdmt zzdmtVar = this.zzb;
        zzdmtVar.zzm(weakReference, "/loadHtml", zzdjaVar);
        zzdmtVar.zzm(new WeakReference(zza), "/showOverlay", new zzdjb(this));
        zzdmtVar.zzm(new WeakReference(zza), "/hideOverlay", new zzdjc(this));
        return zza.zzF();
    }
}
