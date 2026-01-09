package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.DialogInterface;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzeax implements DialogInterface.OnClickListener {
    public final /* synthetic */ zzebe zza;
    public final /* synthetic */ Activity zzb;
    public final /* synthetic */ com.google.android.gms.ads.internal.overlay.zzm zzc;

    public /* synthetic */ zzeax(zzebe zzebeVar, Activity activity, com.google.android.gms.ads.internal.overlay.zzm zzmVar) {
        this.zza = zzebeVar;
        this.zzb = activity;
        this.zzc = zzmVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        zzebe.zzk(this.zza, this.zzb, this.zzc, dialogInterface, i10);
    }
}
