package com.google.android.gms.internal.ads;

import android.webkit.WebView;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzebm implements zzebt {
    public final /* synthetic */ String zza;
    public final /* synthetic */ String zzb;
    public final /* synthetic */ String zzd;
    public final /* synthetic */ zzebw zze;
    public final /* synthetic */ WebView zzf;
    public final /* synthetic */ String zzg;
    public final /* synthetic */ zzebx zzi;
    public final /* synthetic */ String zzc = "javascript";
    public final /* synthetic */ String zzh = "";

    public /* synthetic */ zzebm(String str, String str2, String str3, String str4, zzebw zzebwVar, WebView webView, String str5, String str6, zzebx zzebxVar) {
        this.zza = str;
        this.zzb = str2;
        this.zzd = str4;
        this.zze = zzebwVar;
        this.zzf = webView;
        this.zzg = str5;
        this.zzi = zzebxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzebt
    public final Object zza() {
        return zzebu.zzd(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh, this.zzi);
    }
}
