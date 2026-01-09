package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzesx implements Callable {
    public final /* synthetic */ List zza;
    public final /* synthetic */ Object zzb;
    public final /* synthetic */ boolean zzc;
    public final /* synthetic */ Bundle zzd;
    public final /* synthetic */ Bundle zze;

    public /* synthetic */ zzesx(List list, Object obj, boolean z10, Bundle bundle, Bundle bundle2) {
        this.zza = list;
        this.zzb = obj;
        this.zzc = z10;
        this.zzd = bundle;
        this.zze = bundle2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Object obj;
        Bundle bundle;
        Iterator it2 = this.zza.iterator();
        while (true) {
            obj = this.zzb;
            if (!it2.hasNext()) {
                break;
            }
            zzesu zzesuVar = (zzesu) ((com.google.common.util.concurrent.f) it2.next()).get();
            if (zzesuVar != null) {
                boolean z10 = this.zzc;
                zzesuVar.zzb(obj);
                if (z10) {
                    zzesuVar.zza(obj);
                }
            }
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzcq)).booleanValue() && (bundle = this.zzd) != null) {
            Bundle bundle2 = this.zze;
            long currentTimeMillis = com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis();
            if (obj instanceof zzcue) {
                bundle.putLong(zzdqm.CLIENT_SIGNALS_END.zza(), currentTimeMillis);
                bundle.putBundle("client_sig_latency_key", bundle2);
            } else {
                bundle.putLong(zzdqm.GMS_SIGNALS_END.zza(), currentTimeMillis);
                bundle.putBundle("gms_sig_latency_key", bundle2);
            }
        }
        return obj;
    }
}
