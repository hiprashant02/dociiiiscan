package com.google.android.gms.internal.ads;

import android.content.DialogInterface;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzeay implements DialogInterface.OnClickListener {
    public final /* synthetic */ zzebe zza;
    public final /* synthetic */ com.google.android.gms.ads.internal.overlay.zzm zzb;

    public /* synthetic */ zzeay(zzebe zzebeVar, com.google.android.gms.ads.internal.overlay.zzm zzmVar) {
        this.zza = zzebeVar;
        this.zzb = zzmVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        zzebe.zzc(this.zza, this.zzb, dialogInterface, i10);
    }
}
