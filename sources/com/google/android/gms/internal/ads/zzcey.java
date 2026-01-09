package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.StrictMode;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzcey {
    public static final zzcel zza(Context context, zzcgf zzcgfVar, String str, boolean z10, boolean z11, zzauy zzauyVar, zzbdp zzbdpVar, VersionInfoParcel versionInfoParcel, zzbcx zzbcxVar, com.google.android.gms.ads.internal.zzn zznVar, com.google.android.gms.ads.internal.zza zzaVar, zzbbg zzbbgVar, zzfau zzfauVar, zzfax zzfaxVar, zzebe zzebeVar, zzfbt zzfbtVar, zzdre zzdreVar) {
        zzbci.zza(context);
        try {
            zzcew zzcewVar = new zzcew(context, zzcgfVar, str, z10, z11, zzauyVar, zzbdpVar, versionInfoParcel, null, zznVar, zzaVar, zzbbgVar, zzfauVar, zzfaxVar, zzfbtVar, zzdreVar, zzebeVar);
            StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
            StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().permitDiskWrites().build());
            Object zza = zzcewVar.zza();
            StrictMode.setThreadPolicy(threadPolicy);
            return (zzcel) zza;
        } catch (Throwable th2) {
            throw new zzcex("Webview initialization failed.", th2);
        }
    }
}
