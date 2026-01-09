package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.box.androidsdk.content.models.BoxError;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzdrd {
    final /* synthetic */ zzdre zza;
    private final Map zzb = new ConcurrentHashMap();

    public zzdrd(zzdre zzdreVar) {
        this.zza = zzdreVar;
    }

    public static /* bridge */ /* synthetic */ zzdrd zza(zzdrd zzdrdVar) {
        Map map;
        zzdre zzdreVar = zzdrdVar.zza;
        Map map2 = zzdrdVar.zzb;
        map = zzdreVar.zzc;
        map2.putAll(map);
        return zzdrdVar;
    }

    public final zzdrd zzb(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            this.zzb.put(str, str2);
        }
        return this;
    }

    public final zzdrd zzc(zzfau zzfauVar) {
        zzb("aai", zzfauVar.zzw);
        zzb(BoxError.FIELD_REQUEST_ID, zzfauVar.zzan);
        zzb("ad_format", zzfau.zza(zzfauVar.zzb));
        return this;
    }

    public final zzdrd zzd(zzfax zzfaxVar) {
        zzb("gqi", zzfaxVar.zzb);
        return this;
    }

    public final String zze() {
        zzdrj zzdrjVar;
        zzdrjVar = this.zza.zza;
        return zzdrjVar.zzb(this.zzb);
    }

    public final void zzi() {
        Executor executor;
        executor = this.zza.zzb;
        executor.execute(new zzdrc(this));
    }

    public final void zzj() {
        Executor executor;
        executor = this.zza.zzb;
        executor.execute(new zzdra(this));
    }

    public final void zzk() {
        Executor executor;
        executor = this.zza.zzb;
        executor.execute(new zzdrb(this));
    }
}
