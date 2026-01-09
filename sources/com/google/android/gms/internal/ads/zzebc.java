package com.google.android.gms.internal.ads;

import android.content.DialogInterface;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzebc implements DialogInterface.OnCancelListener {
    public final /* synthetic */ zzebe zza;
    public final /* synthetic */ com.google.android.gms.ads.internal.overlay.zzm zzb;

    public /* synthetic */ zzebc(zzebe zzebeVar, com.google.android.gms.ads.internal.overlay.zzm zzmVar) {
        this.zza = zzebeVar;
        this.zzb = zzmVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        zzebe.zzn(this.zza, this.zzb, dialogInterface);
    }
}
