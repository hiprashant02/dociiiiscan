package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads-api@@24.2.0 */
/* loaded from: classes3.dex */
final class zzfuh extends zzfuj {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzfuh(zzful zzfulVar, CharSequence charSequence, int i10) {
        super(zzfulVar, charSequence);
    }

    @Override // com.google.android.gms.internal.ads.zzfuj
    public final int zzd(int i10) {
        int i11 = i10 + 4000;
        if (i11 < ((zzfuj) this).zzb.length()) {
            return i11;
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzfuj
    public final int zzc(int i10) {
        return i10;
    }
}
