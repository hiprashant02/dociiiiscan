package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
final class zzglk extends zzgdv {
    private final String zza;
    private final zzgtt zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ zzglk(String str, zzgtt zzgttVar, zzgll zzgllVar) {
        this.zza = str;
        this.zzb = zzgttVar;
    }

    public final String toString() {
        String str;
        Object[] objArr = new Object[2];
        objArr[0] = this.zza;
        int ordinal = this.zzb.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    if (ordinal != 4) {
                        str = "UNKNOWN";
                    } else {
                        str = "CRUNCHY";
                    }
                } else {
                    str = "RAW";
                }
            } else {
                str = "LEGACY";
            }
        } else {
            str = "TINK";
        }
        objArr[1] = str;
        return String.format("(typeUrl=%s, outputPrefixType=%s)", objArr);
    }

    @Override // com.google.android.gms.internal.ads.zzgdv
    public final boolean zza() {
        if (this.zzb != zzgtt.RAW) {
            return true;
        }
        return false;
    }
}
