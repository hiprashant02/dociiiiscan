package com.google.android.gms.internal.ads;

import android.content.ComponentName;
import android.content.Context;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzbdh extends androidx.browser.customtabs.e {
    public static final /* synthetic */ int zza = 0;
    private final AtomicBoolean zzb = new AtomicBoolean(false);
    private Context zzc;
    private zzdre zzd;
    private androidx.browser.customtabs.i zze;
    private androidx.browser.customtabs.c zzf;

    public static /* synthetic */ void zzb(zzbdh zzbdhVar, int i10) {
        zzdre zzdreVar = zzbdhVar.zzd;
        if (zzdreVar != null) {
            zzdrd zza2 = zzdreVar.zza();
            zza2.zzb("action", "cct_nav");
            zza2.zzb("cct_navs", String.valueOf(i10));
            zza2.zzj();
        }
    }

    public final void zzf(Context context) {
        String c10;
        if (this.zzf == null && context != null && (c10 = androidx.browser.customtabs.c.c(context, null)) != null) {
            androidx.browser.customtabs.c.a(context, c10, this);
        }
    }

    @Override // androidx.browser.customtabs.e
    public final void onCustomTabsServiceConnected(ComponentName componentName, androidx.browser.customtabs.c cVar) {
        this.zzf = cVar;
        cVar.g(0L);
        this.zze = cVar.e(new zzbdg(this));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.zzf = null;
        this.zze = null;
    }

    public final androidx.browser.customtabs.i zza() {
        if (this.zze == null) {
            zzbzk.zza.execute(new zzbdf(this));
        }
        return this.zze;
    }

    public final void zzd(Context context, zzdre zzdreVar) {
        if (this.zzb.getAndSet(true)) {
            return;
        }
        this.zzc = context;
        this.zzd = zzdreVar;
        zzf(context);
    }

    public final void zze(int i10) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzeM)).booleanValue() && this.zzd != null) {
            zzbzk.zza.execute(new zzbde(this, i10));
        }
    }
}
