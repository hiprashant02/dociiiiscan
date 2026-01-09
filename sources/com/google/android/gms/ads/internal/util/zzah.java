package com.google.android.gms.ads.internal.util;

import android.content.DialogInterface;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zzah implements DialogInterface.OnClickListener {
    public final /* synthetic */ zzau zza;
    public final /* synthetic */ String zzb;

    public /* synthetic */ zzah(zzau zzauVar, String str) {
        this.zza = zzauVar;
        this.zzb = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        zzau.zzg(this.zza, this.zzb, dialogInterface, i10);
    }
}
