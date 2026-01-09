package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzvg implements Runnable {
    public final /* synthetic */ zzdk zza;
    public final /* synthetic */ zzvj zzb;

    public /* synthetic */ zzvg(zzdk zzdkVar, zzvj zzvjVar) {
        this.zza = zzdkVar;
        this.zzb = zzvjVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zza(this.zzb);
    }
}
