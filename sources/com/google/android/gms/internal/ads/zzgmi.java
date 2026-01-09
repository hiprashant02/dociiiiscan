package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicReference;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzgmi {
    private static final zzgmi zza = (zzgmi) zzgnw.zza(new zzgmg());
    private final AtomicReference zzb = new AtomicReference(new zzgnu(new zzgnq(), null));

    public static zzgmi zzc() {
        return zza;
    }

    public final zzgdh zza(zzgnp zzgnpVar, zzgdz zzgdzVar) {
        return ((zzgnu) this.zzb.get()).zza(zzgnpVar, zzgdzVar);
    }

    public final zzgdv zzb(zzgnp zzgnpVar) {
        return ((zzgnu) this.zzb.get()).zzb(zzgnpVar);
    }

    public final zzgnp zzd(zzgdh zzgdhVar, Class cls, zzgdz zzgdzVar) {
        return ((zzgnu) this.zzb.get()).zzc(zzgdhVar, cls, zzgdzVar);
    }

    public final zzgnp zze(zzgdv zzgdvVar, Class cls) {
        return ((zzgnu) this.zzb.get()).zzd(zzgdvVar, cls);
    }

    public final synchronized void zzf(zzglb zzglbVar) {
        AtomicReference atomicReference = this.zzb;
        zzgnq zzgnqVar = new zzgnq((zzgnu) atomicReference.get());
        zzgnqVar.zza(zzglbVar);
        atomicReference.set(new zzgnu(zzgnqVar, null));
    }

    public final synchronized void zzg(zzglf zzglfVar) {
        AtomicReference atomicReference = this.zzb;
        zzgnq zzgnqVar = new zzgnq((zzgnu) atomicReference.get());
        zzgnqVar.zzb(zzglfVar);
        atomicReference.set(new zzgnu(zzgnqVar, null));
    }

    public final synchronized void zzh(zzgmn zzgmnVar) {
        AtomicReference atomicReference = this.zzb;
        zzgnq zzgnqVar = new zzgnq((zzgnu) atomicReference.get());
        zzgnqVar.zzc(zzgmnVar);
        atomicReference.set(new zzgnu(zzgnqVar, null));
    }

    public final synchronized void zzi(zzgmr zzgmrVar) {
        AtomicReference atomicReference = this.zzb;
        zzgnq zzgnqVar = new zzgnq((zzgnu) atomicReference.get());
        zzgnqVar.zzd(zzgmrVar);
        atomicReference.set(new zzgnu(zzgnqVar, null));
    }

    public final boolean zzj(zzgnp zzgnpVar) {
        return ((zzgnu) this.zzb.get()).zzi(zzgnpVar);
    }

    public final boolean zzk(zzgnp zzgnpVar) {
        return ((zzgnu) this.zzb.get()).zzj(zzgnpVar);
    }
}
