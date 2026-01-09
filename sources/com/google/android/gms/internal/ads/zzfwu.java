package com.google.android.gms.internal.ads;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzfwu extends zzfuw {
    private final zzfww zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzfwu(zzfww zzfwwVar, int i10) {
        super(zzfwwVar.size(), i10);
        this.zza = zzfwwVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfuw
    protected final Object zza(int i10) {
        return this.zza.get(i10);
    }
}
