package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzboj {
    private final zzbnm zza;
    private com.google.common.util.concurrent.f zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzboj(zzbnm zzbnmVar) {
        this.zza = zzbnmVar;
    }

    private final void zzd() {
        if (this.zzb == null) {
            zzbzp zzbzpVar = new zzbzp();
            this.zzb = zzbzpVar;
            this.zza.zzb(null).zzj(new zzbog(zzbzpVar), new zzboh(zzbzpVar));
        }
    }

    public final zzbom zza(String str, zzbnt zzbntVar, zzbns zzbnsVar) {
        zzd();
        return new zzbom(this.zzb, "google.afma.activeView.handleUpdate", zzbntVar, zzbnsVar);
    }

    public final void zzb(String str, zzbjj zzbjjVar) {
        zzd();
        this.zzb = zzgbs.zzn(this.zzb, new zzboi(str, zzbjjVar), zzbzk.zzg);
    }

    public final void zzc(String str, zzbjj zzbjjVar) {
        this.zzb = zzgbs.zzm(this.zzb, new zzbof(str, zzbjjVar), zzbzk.zzg);
    }
}
