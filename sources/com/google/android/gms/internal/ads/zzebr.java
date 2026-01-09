package com.google.android.gms.internal.ads;

import android.webkit.WebView;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzebr implements zzebt {
    public final /* synthetic */ VersionInfoParcel zza;
    public final /* synthetic */ WebView zzb;

    public /* synthetic */ zzebr(VersionInfoParcel versionInfoParcel, WebView webView, boolean z10) {
        this.zza = versionInfoParcel;
        this.zzb = webView;
    }

    @Override // com.google.android.gms.internal.ads.zzebt
    public final Object zza() {
        VersionInfoParcel versionInfoParcel = this.zza;
        int i10 = versionInfoParcel.buddyApkVersion;
        int i11 = versionInfoParcel.clientJarVersion;
        return zzfkg.zzb(zzfki.zza("Google", i10 + "." + i11), this.zzb, true);
    }
}
