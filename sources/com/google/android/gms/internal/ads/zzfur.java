package com.google.android.gms.internal.ads;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-ads-api@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzfur implements zzfuo {
    private static final zzfuo zza = new zzfuq();
    private final zzfuv zzb = new zzfuv();
    private volatile zzfuo zzc;
    private Object zzd;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzfur(zzfuo zzfuoVar) {
        this.zzc = zzfuoVar;
    }

    public final String toString() {
        Object obj = this.zzc;
        if (obj == zza) {
            obj = "<supplier that returned " + String.valueOf(this.zzd) + ">";
        }
        return "Suppliers.memoize(" + String.valueOf(obj) + ")";
    }

    @Override // com.google.android.gms.internal.ads.zzfuo
    public final Object zza() {
        zzfuo zzfuoVar = this.zzc;
        zzfuo zzfuoVar2 = zza;
        if (zzfuoVar != zzfuoVar2) {
            synchronized (this.zzb) {
                if (this.zzc != zzfuoVar2) {
                    Object zza2 = this.zzc.zza();
                    this.zzd = zza2;
                    this.zzc = zzfuoVar2;
                    return zza2;
                }
            }
        }
        return this.zzd;
    }
}
