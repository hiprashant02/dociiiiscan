package com.google.android.gms.ads.internal.util;

import android.content.DialogInterface;
import java.util.concurrent.atomic.AtomicInteger;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zzap implements DialogInterface.OnClickListener {
    public final /* synthetic */ zzau zza;
    public final /* synthetic */ AtomicInteger zzb;
    public final /* synthetic */ int zzc;
    public final /* synthetic */ int zzd;
    public final /* synthetic */ int zze;

    public /* synthetic */ zzap(zzau zzauVar, AtomicInteger atomicInteger, int i10, int i11, int i12) {
        this.zza = zzauVar;
        this.zzb = atomicInteger;
        this.zzc = i10;
        this.zzd = i11;
        this.zze = i12;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        zzau.zzf(this.zza, this.zzb, this.zzc, this.zzd, this.zze, dialogInterface, i10);
    }
}
