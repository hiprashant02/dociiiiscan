package com.google.android.gms.internal.ads;

import android.content.DialogInterface;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzeaw implements DialogInterface.OnCancelListener {
    public final /* synthetic */ com.google.android.gms.ads.internal.overlay.zzm zza;

    public /* synthetic */ zzeaw(com.google.android.gms.ads.internal.overlay.zzm zzmVar) {
        this.zza = zzmVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        com.google.android.gms.ads.internal.overlay.zzm zzmVar = this.zza;
        if (zzmVar != null) {
            zzmVar.zzb();
        }
    }
}
