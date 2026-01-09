package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.browser.customtabs.d;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.Executor;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzedu implements zzecf {
    private final Context zza;
    private final zzdfe zzb;
    private final Executor zzc;
    private final zzfat zzd;
    private final zzdre zze;

    public zzedu(Context context, Executor executor, zzdfe zzdfeVar, zzfat zzfatVar, zzdre zzdreVar) {
        this.zza = context;
        this.zzb = zzdfeVar;
        this.zzc = executor;
        this.zzd = zzfatVar;
        this.zze = zzdreVar;
    }

    public static /* synthetic */ com.google.common.util.concurrent.f zzd(zzedu zzeduVar, Uri uri, zzfbg zzfbgVar, zzfau zzfauVar, zzfax zzfaxVar, Object obj) {
        try {
            androidx.browser.customtabs.d a10 = new d.C0028d().a();
            a10.f1995a.setData(uri);
            com.google.android.gms.ads.internal.overlay.zzc zzcVar = new com.google.android.gms.ads.internal.overlay.zzc(a10.f1995a, null);
            zzbzp zzbzpVar = new zzbzp();
            zzdeb zzd = zzeduVar.zzb.zzd(new zzcqw(zzfbgVar, zzfauVar, null), new zzdee(new zzedt(zzeduVar, zzbzpVar, zzfauVar), null));
            zzbzpVar.zzc(new AdOverlayInfoParcel(zzcVar, null, zzd.zza(), null, new VersionInfoParcel(0, 0, false), null, null, zzfaxVar.zzb));
            zzeduVar.zzd.zza();
            return zzgbs.zzh(zzd.zzg());
        } catch (Throwable th2) {
            int i10 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzh("Error in CustomTabsAdRenderer", th2);
            throw th2;
        }
    }

    private static String zze(zzfau zzfauVar) {
        try {
            return zzfauVar.zzv.getString("tab_url");
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzecf
    public final com.google.common.util.concurrent.f zza(zzfbg zzfbgVar, zzfau zzfauVar) {
        Uri uri;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zznd)).booleanValue()) {
            zzdrd zza = this.zze.zza();
            zza.zzb("action", "cstm_tbs_rndr");
            zza.zzj();
        }
        String zze = zze(zzfauVar);
        if (zze != null) {
            uri = Uri.parse(zze);
        } else {
            uri = null;
        }
        return zzgbs.zzn(zzgbs.zzh(null), new zzeds(this, uri, zzfbgVar, zzfauVar, zzfbgVar.zzb.zzb), this.zzc);
    }

    @Override // com.google.android.gms.internal.ads.zzecf
    public final boolean zzb(zzfbg zzfbgVar, zzfau zzfauVar) {
        Context context = this.zza;
        if ((context instanceof Activity) && zzbdj.zzg(context) && !TextUtils.isEmpty(zze(zzfauVar))) {
            return true;
        }
        return false;
    }
}
