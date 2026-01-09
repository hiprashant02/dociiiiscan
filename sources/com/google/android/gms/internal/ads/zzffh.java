package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzffh implements Runnable {
    public final /* synthetic */ zzffj zza;
    public final /* synthetic */ zzfez zzb;

    public /* synthetic */ zzffh(zzffj zzffjVar, zzfez zzfezVar) {
        this.zza = zzffjVar;
        this.zzb = zzfezVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzffm zzffmVar;
        zzffmVar = this.zza.zza.zzd;
        zzffmVar.zzc(this.zzb);
    }
}
