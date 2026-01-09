package com.google.android.gms.internal.ads;

import android.media.AudioTrack;
import android.os.Handler;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzqm implements Runnable {
    public final /* synthetic */ AudioTrack zza;
    public final /* synthetic */ zzqc zzb;
    public final /* synthetic */ Handler zzc;
    public final /* synthetic */ zzpz zzd;

    public /* synthetic */ zzqm(AudioTrack audioTrack, zzqc zzqcVar, Handler handler, zzpz zzpzVar) {
        this.zza = audioTrack;
        this.zzb = zzqcVar;
        this.zzc = handler;
        this.zzd = zzpzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzrf.zzI(this.zza, this.zzb, this.zzc, this.zzd);
    }
}
