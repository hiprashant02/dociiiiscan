package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
abstract class zzafm {
    protected final zzaei zza;

    /* JADX INFO: Access modifiers changed from: protected */
    public zzafm(zzaei zzaeiVar) {
        this.zza = zzaeiVar;
    }

    protected abstract boolean zza(zzek zzekVar);

    protected abstract boolean zzb(zzek zzekVar, long j10);

    public final boolean zzf(zzek zzekVar, long j10) {
        if (zza(zzekVar) && zzb(zzekVar, j10)) {
            return true;
        }
        return false;
    }
}
